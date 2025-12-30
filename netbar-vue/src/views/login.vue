<template>
  <div class="login" id="login-app">
    <div class="login-box">
      <img src="@/assets/logo/login-l.png" style="width: 60%; height: auto">
      <div class="login-form">
        <!--登录表单-->
        <el-form ref="loginRef" :model="loginForm" :rules="loginRules" v-if="isLogin">
          <div class="login-form-title">
            <img src="@/assets/logo/logo.png" style=" height: 100px;">
          </div>
          <el-form-item prop="username"  class="login-item">
            <el-input class="login-input" v-model="loginForm.username" type="text" auto-complete="off" placeholder="账号"
                      maxlength="20"
                      :prefix-icon="User"/>
          </el-form-item>
          <el-form-item prop="password"  class="login-item">
            <el-input class="login-input" v-model="loginForm.password" type="password" placeholder="密码"
                      :prefix-icon="Lock"
                      maxlength="20"
                      @keyup.enter="handleLogin"/>
          </el-form-item>
          <el-checkbox v-model="loginForm.rememberMe" style="margin: 0px 0px 25px 0px">记住密码</el-checkbox>
          <el-form-item style="width:100%;">
            <el-button :loading="loading" class="login-btn" type="primary" style="width:100%;"
                       @click.prevent="handleLogin">
              <span v-if="!loading">登录</span>
              <span v-else>登录中...</span>
            </el-button>
          </el-form-item>
          <el-form-item class="flex">
            <el-link type="info" :underline="false" @click="isLogin=false;clearLoginForm();">立即注册</el-link>
          </el-form-item>
        </el-form>
        <!--注册表单-->
        <el-form ref="loginRef" :model="loginForm" :rules="loginRules" v-else>
          <div class="login-form-title">
            <img src="@/assets/logo/logo.png" style=" height: 100px;">
          </div>
          <el-form-item prop="username" class="login-item">
            <el-input class="login-input" v-model="loginForm.username" type="text" auto-complete="off" placeholder="账号"
                      maxlength="20"
                      :prefix-icon="User"/>
          </el-form-item>
          <el-form-item prop="password" class="login-item">
            <el-input class="login-input" v-model="loginForm.password" type="password" placeholder="密码"
                      :prefix-icon="Lock"
                      maxlength="20"/>
          </el-form-item>
          <el-form-item prop="rePassword" class="login-item">
            <el-input class="login-input" v-model="loginForm.rePassword" type="password" placeholder="确认密码"
                      :prefix-icon="Lock"
                      maxlength="20"
                      @keyup.enter="handleRegister"/>
          </el-form-item>
          <el-form-item style="width:100%;">
            <el-button :loading="loading" class="login-btn" type="primary" style="width:100%;"
                       @click.prevent="handleRegister">
              <span v-if="!loading">注册</span>
              <span v-else>注册中...</span>
            </el-button>
          </el-form-item>
          <el-form-item class="flex">
            <el-link type="info" :underline="false" @click="isLogin=true;clearLoginForm();">返回登录</el-link>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import {ref} from 'vue'
import {User, Lock} from '@element-plus/icons-vue'
import {loginService,register} from '@/api/login.js'
import {ElMessage} from "element-plus";
import router from "../router";
import {useTokenStore} from '@/stores/token.js'
//设置显示注册表单或登录表单，默认显示注册表单
const isLogin = ref(true);
const loading = ref(false);

//调用useTokenStore得到转态
const tokenStore = useTokenStore();

//注册表单数据模型
const loginForm = ref({
  username: 'admin',
  password: '123456',
  rememberMe: false,
  rePassword: '',
});

//自定义确认密码的校验函数
const rePasswordValid = (rule, value, callback) => {
  if (value == null || value === '') {
    return callback(new Error('请再次确认密码'));
  }
  if (loginForm.value.password !== value) {
    return callback(new Error('两次输入密码不一致'))
  }
};

//注册表单的校验模型
const loginRules = ref({
  username: [
    {required: true, message: '请输入用户名', trigger: 'blur'},
    {min: 5, max: 16, message: '用户名长度必须为5-16位', trigger: 'blur'}
  ],
  passwod: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {min: 5, max: 16, message: '密码长度必须为5-16位', trigger: 'blur'}
  ],
  rePassword: [
    {validator: rePasswordValid, trigger: 'blur'}
  ],
});

//清空注册表单数据模型的数据
const clearLoginForm = () => {
  loginForm.value = {
    username: '',
    password: '',
    rememberMe: false,
    rePassword: '',
  };
};

//登录事件函数
const handleLogin = async () => {
  console.log("登录...");
  let result = await loginService(loginForm.value.username,loginForm.value.password);
  console.log(result)
  console.log(result.data);
  if (result.code == 200) {
    tokenStore.setToken(result.data)  //保存token
    
    ElMessage.success(result.message ? result.message : '登录成功!'); // alert('登录成功!')
    
    router.push('/main')
  } else {
    ElMessage.error(result.message ? result.message : '登录失败!'); //alert('登录失败!')
  }
}

//注册事件函数
const handleRegister = () => {
  console.log("注册...");
  register(loginForm.value).then(result => { 
    if (result.code == 200) {
      ElMessage.success(result.message ? result.message : '注册成功!'); // alert('注册成功!')
      isLogin.value = true;
      clearLoginForm();
    } else {
      ElMessage.error(result.message ? result.message : '注册失败!'); //alert('注册失败!')
    }
  })
}
</script>

<style scoped src="@/assets/styles/login.scss">
</style>