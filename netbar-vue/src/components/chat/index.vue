<template>
    <div class="chat-container">
        <div class="chat-header">
            <h3>群聊聊天室</h3>
        </div>
        <el-scrollbar ref="scrollRef" class="chat-list" style="height: 400px;">
            <div v-for="msg in chatList" :key="msg.id"
                :class="['chat-item', msg.fromUser === userId.value ? 'out' : 'in']">
                <img :src="msg.fromUser === userId.value ? myAvatar : otherAvatar" class="avatar" />
                <div class="bubble-wrapper">
                    <div class="username">
                        {{ msg.fromUser === userId.value ? '我' : '对方' }}
                        <span class="timestamp">{{ formatTime(msg.timestamp) }}</span>
                    </div>
                    <div class="chat-bubble" v-html="msg.content"></div>
                </div>
            </div>
        </el-scrollbar>

        <div class="chat-input-area">
            <div class="editor-wrapper">
                <quill-editor v-model:content="inputMessage" content-type="html" theme="snow" style="height: 100px;" />
            </div>
            <el-button type="primary" @click="sendMessage" class="send-btn">发送</el-button>
        </div>

    </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { getChatHistory } from '@/api/chat.js'
import { userInfoService } from '@/api/login.js'
import { QuillEditor } from '@vueup/vue-quill'
import '@vueup/vue-quill/dist/vue-quill.snow.css';

components: {
    QuillEditor
}
const chatList = ref([])
const socket = ref(null)
const inputMessage = ref('')
const userId = ref(0)

const myAvatar = 'https://cdn-icons-png.flaticon.com/512/194/194938.png' // 示例自己头像
const otherAvatar = 'https://cdn-icons-png.flaticon.com/512/194/194935.png' // 示例对方头像

const scrollRef = ref(null)

const getUserInfo = async () => {
    try {
        const res = await userInfoService()
        userId.value = Number(res.data.id)
    } catch (e) {
        console.error('获取用户信息失败:', e)
    }
}

const connectWebSocket = () => {
    socket.value = new WebSocket(`ws://localhost:8888/ws/chat?userId=${encodeURIComponent(userId.value)}`)

    socket.value.onopen = () => {
        console.log('✅ WebSocket连接成功')
    }

    socket.value.onmessage = (event) => {
        const message = JSON.parse(event.data)
        if (message.fromUser === userId.value) return
        // chatList.value.push(message)
        scrollToBottom()
    }

    socket.value.onclose = () => {
        console.log('❌ WebSocket连接关闭')
    }

    socket.value.onerror = (err) => {
        console.error('💥 WebSocket发生错误', err)
    }
}

const sendMessage = () => {
    if (!inputMessage.value.trim()) return
    if (!socket.value || socket.value.readyState !== WebSocket.OPEN) {
        console.warn('WebSocket 未连接，不能发送消息')
        return
    }
    const msg = {
        from: userId.value.toString(),
        content: inputMessage.value.trim(),
        timestamp: new Date().toISOString(),
    }
    socket.value.send(JSON.stringify(msg))
    chatList.value.push(msg)
    inputMessage.value = ''
    scrollToBottom()
}

const scrollToBottom = () => {
    nextTick(() => {
        if (scrollRef.value) {
            const container = scrollRef.value.$el || scrollRef.value.$refs.wrap || scrollRef.value.$el
            container.scrollTop = container.scrollHeight
        }
    })
}

const formatTime = (time) => {
    if (!time) return ''
    const date = new Date(time)
    const h = date.getHours().toString().padStart(2, '0')
    const m = date.getMinutes().toString().padStart(2, '0')
    const s = date.getSeconds().toString().padStart(2, '0')
    return `${h}:${m}:${s}`
}

onMounted(async () => {
    await getUserInfo()
    const res = await getChatHistory()
    if (res.code === 200) {
        chatList.value = res.data.map(msg => ({
            ...msg,
            timestamp: msg.timestamp || new Date().toISOString()
        }))
        scrollToBottom()
    }
    connectWebSocket()
})
</script>

<style scoped>
.chat-container {
    max-width: 600px;
    margin: 20px auto;
    border: 1px solid #dcdcdc;
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    height: 600px;
    background: #f7f7f7;
}

.chat-header {
    padding: 12px 20px;
    background-color: #09bb07;
    color: white;
    font-weight: 600;
    font-size: 18px;
    border-top-left-radius: 8px;
    border-top-right-radius: 8px;
}

.chat-list {
    flex: 1;
    padding: 15px 20px;
    overflow-y: auto;
    background-color: #fff;
}

.chat-item {
    display: flex;
    margin-bottom: 15px;
    align-items: flex-start;
}

.chat-item.in {
    flex-direction: row;
}

.chat-item.out {
    flex-direction: row-reverse;
}

.avatar {
    width: 40px;
    height: 40px;
    border-radius: 50%;
    margin: 0 10px;
    user-select: none;
    object-fit: cover;
}

.bubble-wrapper {
    max-width: 70%;
    display: flex;
    flex-direction: column;
}

.username {
    font-size: 12px;
    color: #666;
    margin-bottom: 3px;
    display: flex;
    justify-content: space-between;
}

.timestamp {
    font-size: 10px;
    color: #999;
    margin-left: 8px;
}

.chat-bubble {
  /* 保持圆角气泡样式 */
  border-radius: 15px;
  padding: 10px 15px;
  word-break: break-word;
  overflow-wrap: break-word;
}
.chat-bubble strong {
  font-weight: bold;
}
/* 富文本中的图片自动缩放 */
.chat-bubble img {
  max-width: 100%;
  height: auto;
  border-radius: 6px;
}
.chat-bubble em {
  font-style: italic;
}
.chat-item.in .chat-bubble {
    background-color: #e5e5ea;
    color: #000;
    border-bottom-left-radius: 0;
}

.chat-item.out .chat-bubble {
    background-color: #09bb07;
    color: white;
    border-bottom-right-radius: 0;
}
/* 输入区域整体样式 */
.chat-input-area {
  display: flex;
  align-items: flex-end;
  padding: 12px 20px;
  background-color: #f0f0f0;
  border-top: 1px solid #dcdcdc;
  border-bottom-left-radius: 8px;
  border-bottom-right-radius: 8px;
}

.chat-input {
    flex: 1;
    margin-right: 12px;
}

/* 富文本编辑器容器 */
.editor-wrapper {
  flex: 1;
  background: white;
  border: 1px solid #dcdcdc;
  border-radius: 8px;
  overflow: hidden;
  margin-right: 12px;
}

/* 富文本内部样式优化（让其看起来干净） */
.editor-wrapper .ql-container {
  border: none !important;
  font-size: 14px;
}

.editor-wrapper .ql-toolbar {
  border: none !important;
  border-bottom: 1px solid #eee !important;
}

/* 发送按钮 */
.send-btn {
  min-width: 80px;
  height: 40px;
}
</style>
