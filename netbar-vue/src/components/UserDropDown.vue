<template>
    <el-dropdown trigger="click" @command="handleCommand">
        <div class="right-menu cursor-pointer flex items-center space-x-2">
            <!-- 头像 -->
            <el-avatar shape="square" :size="size" :src="squareUrl" />

            <!-- 用户名 -->
            <div class="avatar-wrapper">{{ userInfo.username }}</div>

            <!-- 下拉箭头图标 -->
            <svg class="w-4 h-4 text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"
                xmlns="http://www.w3.org/2000/svg">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
            </svg>
        </div>

        <!-- 下拉菜单 -->
        <template #dropdown>
            <el-dropdown-menu>
                <el-dropdown-item command="profile">个人资料</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
        </template>
    </el-dropdown>
</template>

<script setup>
import { defineProps } from 'vue'
import { useRouter } from 'vue-router'

const props = defineProps({
    squareUrl: {
        type: String,
        default: 'https://picsum.photos/200'
    },
    size: {
        type: [String, Number],
        default: 36
    },
    userInfo: {
        type: Object,
        required: true,
        default: () => ({
            username: 'admin'
        })
    }
})

const router = useRouter()

// 命令处理函数
const handleCommand = (command) => {
    if (command === 'profile') {
        router.push('/profile')
    } else if (command === 'logout') {
        // 这里调用你的退出登录逻辑，例如清空 token、重定向等
        console.log('准备退出登录...')
        // 示例：this.$store.dispatch('logout');
        router.push('/login')
    }
}
</script>

<style scoped>
.right-menu {
    display: flex;
    align-items: center;
    padding: 8px 16px;
    transition: background-color 0.3s;
}

.avatar-wrapper {
    font-size: 14px;
    color: #333;
}

.el-dropdown-menu__item:hover {
    background-color: #f5f7fa;
}
</style>