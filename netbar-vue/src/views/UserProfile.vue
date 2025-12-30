<template>
    <div class="container">
        <el-card class="profile-card" shadow="hover">
            <!-- 标题 -->
            <template #header>
                <div class="header-text">个人信息</div>
            </template>

            <!-- 内容区 -->
            <div class="content">
                <!-- 头像区域 -->
                <div class="avatar-section">
                    <el-avatar :size="120" :src="form.avatarUrl || 'https://picsum.photos/200'" class="avatar" />
                    <el-upload :show-file-list="false" :on-success="handleAvatarSuccess"
                        :before-upload="beforeAvatarUpload" :http-request="uploadToServer">
                        <el-button type="primary" size="small" round>更换头像</el-button>
                    </el-upload>
                </div>

                <!-- 表单区域 -->
                <div class="form-section">
                    <el-form ref="formRef" :model="form" label-width="100px">
                        <el-form-item label="用户名">
                            <el-input v-model="form.username" disabled />
                        </el-form-item>

                        <el-form-item label="手机号">
                            <el-input v-model="form.phone" />
                        </el-form-item>

                        <el-form-item label="邮箱">
                            <el-input v-model="form.email" />
                        </el-form-item>

                        <el-form-item label="注册时间">
                            <el-input :value="formatDate(userInfo.addedTime)" disabled />
                        </el-form-item>

                        <el-form-item label="余额">
                            <el-input v-model="form.balance" disabled />
                        </el-form-item>


                        <el-form-item>
                            <el-button type="primary" @click="cancel" round>返回</el-button>
                            <el-button type="primary" @click="submitForm" round>保存修改</el-button>
                        </el-form-item>
                    </el-form>
                </div>
            </div>

            <!-- 实名认证区域 -->
            <div class="verification-section">
                <h3 class="verification-title">实名认证</h3>

                <div v-if="userInfo.isVerified === 0" class="not-verified">
                    <p>您尚未完成实名认证，请进行身份验证以解锁更多功能。</p>
                    <div class="btn-group">
                        <el-button type="warning" @click="dialogVisible = true" round>立即实名认证</el-button>
                        <el-button @click="uploadIdCard" plain round>上传身份证图片</el-button>
                    </div>
                </div>

                <div v-else class="verified">
                    <p>您已完成实名认证，已绑定身份证信息。</p>
                </div>
            </div>
        </el-card>

        <!-- 实名认证弹窗 -->
        <el-dialog title="实名认证" v-model="dialogVisible" width="30%">
            <el-form :model="realNameForm" label-width="80px">
                <el-form-item label="姓名">
                    <el-input v-model="realNameForm.idCardName" placeholder="请输入真实姓名" />
                </el-form-item>

                <el-form-item label="身份证号">
                    <el-input v-model="realNameForm.idCardNumber" placeholder="请输入18位身份证号码" />
                </el-form-item>
            </el-form>

            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible = false" round>取消</el-button>
                    <el-button type="primary" @click="submitRealName" :loading="loading" round>提交认证</el-button>
                </div>
            </template>
        </el-dialog>

        <input type="file" ref="idCardInput" accept="image/*" @change="processIdCardImage" hidden />
    </div>
</template>

<style scoped>
.container {
    height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    background: linear-gradient(135deg, #bfdbfe, #6366f1);
    /* 淡蓝到靛青渐变 */
    padding: 20px;
    box-sizing: border-box;
}

.profile-card {
    width: 100%;
    max-width: 720px;
    border-radius: 16px;
    box-shadow: 0 8px 20px rgb(0 0 0 / 0.12);
    padding: 30px;
    background-color: #fff;
    box-sizing: border-box;
}

/* 标题 */
.header-text {
    text-align: center;
    font-size: 24px;
    font-weight: 600;
    color: #334155;
    /* 深灰蓝 */
}

/* 内容区 */
.content {
    display: flex;
    flex-wrap: wrap;
    margin-top: 20px;
    gap: 32px;
    justify-content: center;
}

/* 头像区域 */
.avatar-section {
    flex: 1 1 220px;
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 16px;
}

.avatar {
    box-shadow: 0 2px 8px rgb(0 0 0 / 0.15);
    border-radius: 50%;
}

/* 表单区域 */
.form-section {
    flex: 2 1 400px;
}

/* 实名认证区域 */
.verification-section {
    margin-top: 40px;
    border-top: 1px solid #cbd5e1;
    padding-top: 24px;
    text-align: center;
    color: #475569;
}

.verification-title {
    font-weight: 600;
    font-size: 20px;
    margin-bottom: 16px;
}

/* 未认证提示 */
.not-verified {
    background-color: #fef3c7;
    border-left: 6px solid #fbbf24;
    padding: 16px;
    border-radius: 8px;
    color: #92400e;
    margin-bottom: 16px;
}

/* 按钮组 */
.btn-group {
    display: flex;
    justify-content: center;
    gap: 12px;
}

/* 已认证提示 */
.verified {
    background-color: #dcfce7;
    border-left: 6px solid #4ade80;
    padding: 16px;
    border-radius: 8px;
    color: #166534;
}

/* 弹窗底部按钮 */
.dialog-footer {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    padding: 8px 0 0;
}
</style>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import Tesseract from 'tesseract.js';
import { userInfoService, updateUserInfo, updateUserAuth, uploadFile } from '@/api/login'
const router = useRouter()
const userInfo = ref({})
const form = ref({
    username: '',
    phone: '',
    email: '',
    addedTime: '',
    avatarUrl: '',
    isVerified: 1,
    isRole: 0
})
// 实名认证表单
const realNameForm = ref({
    userId: '',
    idCardName: '',
    idCardNumber: ''
})
const fetchUserInfo = () => {
    userInfoService()
        .then(res => {
            if (res.code === 200) {
                userInfo.value = res.data;
                form.value = res.data
            }
        })
        .catch(err => {
            ElMessage.error(err.message ? err.message : '用户信息获取失败!')
        });
}
// 用户信息




const dialogVisible = ref(false)
const loading = ref(false)

const cancel = () => {
    dialogVisible.value = false
    router.push('/')
}
// 文件上传相关
const idCardInput = ref(null)

// 格式化日期
const formatDate = (dateString) => {
    const date = new Date(dateString)
    return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
}

// 提交基本信息更新
const submitForm = () => {
    setTimeout(() => {
        userInfo.value = { ...form.value }
        updateUserInfo(userInfo.value).then(res => {
            ElMessage.success('信息更新成功')
        })

    }, 500)
}


// 上传前校验
const beforeAvatarUpload = (file) => {
    const isValidType = ['image/jpeg', 'image/png'].includes(file.type)
    const isValidSize = file.size / 1024 / 1024 < 2

    if (!isValidType) {
        ElMessage.error('只能上传 JPG/PNG 格式图片!')
        return false
    }

    if (!isValidSize) {
        ElMessage.error('图片大小不能超过 2MB!')
        return false
    }

    return true
}
const uploadToServer = async (option) => {
    const formData = new FormData();
    formData.append('file', option.file);

    try {
        uploadFile(formData).then(res => {
            if (res.code != 200) {
                ElMessage.error('上传失败!');
                return;
            }
            // 1. 获取后端返回的图片访问URL
            const imageUrl = res.data;
            console.log(imageUrl);
            console.log(res.data);
            // 2. 调用接口保存图片URL到数据库（更新用户头像字段）
            form.value.avatarUrl = imageUrl;  // 本地更新，方便页面立即刷新
            updateUserInfo({ ...form.value, avatarUrl: imageUrl });
            ElMessage.success('头像上传成功');

            option.onSuccess({ url: imageUrl });
        })
        // res 是返回的图片URL


    } catch (error) {
        ElMessage.error('头像上传失败');
        option.onError(error);
    }
};
// 打开身份证上传
const uploadIdCard = () => {
    idCardInput.value.click()
}

const processIdCardImage = async (event) => {
    const file = event.target.files[0];
    event.target.value = ''; // 避免多次上传同一文件无法触发

    if (!file) return;

    ElMessage.info('正在识别身份证，请稍候...');

    try {
        // 用 canvas 预处理图像（转换为灰度图）
        const imageBitmap = await createImageBitmap(file);
        const canvas = document.createElement('canvas');
        const ctx = canvas.getContext('2d');
        canvas.width = imageBitmap.width;
        canvas.height = imageBitmap.height;
        ctx.drawImage(imageBitmap, 0, 0);

        // 灰度化
        const imageData = ctx.getImageData(0, 0, canvas.width, canvas.height);
        const data = imageData.data;
        for (let i = 0; i < data.length; i += 4) {
            const avg = (data[i] + data[i + 1] + data[i + 2]) / 3;
            data[i] = data[i + 1] = data[i + 2] = avg; // 灰度
        }
        ctx.putImageData(imageData, 0, 0);

        // 转 base64 提供给 OCR
        const base64Image = canvas.toDataURL('image/jpeg');

        // OCR 识别
        const { data: { text } } = await Tesseract.recognize(
            base64Image,
            'chi_sim',
            {

                tessedit_char_whitelist: '姓名号码0123456789Xx',

                logger: m => console.log(m)
            }
        );

        console.log('识别原文：', text);

        // 高容错正则匹配
        const nameMatch = text.match(/姓\s*名[:：]?\s*([^\n\s]{2,4})/) || text.match(/姓名[:：]?\s*([^\n\s]{2,4})/);
        const idMatch = text.match(/\d{6}(19|20)\d{2}(0[1-9]|1[0-2])([0-2][1-9]|3[01])\d{3}[\dXx]/);

        const idCardName = nameMatch ? nameMatch[1] : '';
        const idCardNumber = idMatch ? idMatch[0] : '';

        realNameForm.value.idCardName = idCardName;
        realNameForm.value.idCardNumber = idCardNumber;

        if (!idCardName || !idCardNumber) {
            ElMessage.warning('识别不完整，请手动补全信息');
        } else {
            ElMessage.success('身份证识别成功，已自动填写');
        }

        dialogVisible.value = true;

    } catch (err) {
        console.error('OCR识别失败', err);
        ElMessage.error('识别失败，请上传清晰身份证图片');
    }
};



// 提交实名认证
const submitRealName = () => {
    const idCardRegex = /^[1-9]\d{5}(18|19|20)\d{2}((0[0-9])|(1[0-2]))(([0-2][0-9])|3[0-1])\d{3}[\dxX]$/

    if (!idCardRegex.test(realNameForm.value.idCardNumber)) {
        ElMessage.error('身份证号码格式不正确')
        return
    }

    loading.value = true

    // 模拟后端请求
    setTimeout(() => {
        userInfo.value.isVerified = 1
        realNameForm.value.userId = userInfo.value.id
        updateUserInfo(userInfo.value).then(res => {
            ElMessage.success('信息更新成功')
        })
        updateUserAuth(realNameForm.value).then(res => {
            ElMessage.success('信息更新成功')
        })
        dialogVisible.value = false
        ElMessage.success('实名认证成功')
        loading.value = false
    }, 1000)
}

onMounted(() => {
    fetchUserInfo()
})
</script>
