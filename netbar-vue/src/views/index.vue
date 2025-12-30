<template>
  <el-container style="height: 100vh;">
    <!-- 侧边栏 -->
    <el-aside width="220px" style="background-color: #343744; color: #bfcbd9;">
      <div class="logo" style="height: 70px; text-align: center; padding: 10px 0;">
        <img src="@/assets/logo/logo.png" alt="logo" style="height: 50px;" />
      </div>
      <el-scrollbar wrap-class="scrollbar-wrapper" style="height: calc(100% - 70px);">
        <el-menu :default-active="defAct" :unique-opened="false" :collapse-transition="false" background-color="#343744"
          text-color="#bfcbd9" active-text-color="#f4f4f5" router>
          <template v-for="(item, index) in menuList" :key="index">
            <el-sub-menu v-if="item.children" :index="index + ''">
              <template #title>
                <span>{{ item.name }}</span>
              </template>
              <el-menu-item v-for="(sub, subIndex) in item.children" :key="subIndex"
                :index="item.path + '/' + sub.path">
                <router-link :to="item.path + '/' + sub.path" style="color: inherit; display: block;">
                  {{ sub.name }}
                </router-link>
              </el-menu-item>
            </el-sub-menu>
            <el-menu-item v-else :index="item.path">
              <router-link :to="item.path" style="color: inherit; display: block;">
                {{ item.name }}
              </router-link>
            </el-menu-item>
          </template>
        </el-menu>
      </el-scrollbar>
    </el-aside>

    <!-- 右侧内容 -->
    <el-container>
      <el-header
        style="background-color: #fff; display: flex; justify-content: space-between; align-items: center; padding: 0 20px; box-shadow: 0 2px 4px rgb(0 0 0 / 0.1);">
        <div class="head-label" style="display: flex; align-items: center;">
          <el-button v-if="goBackFlag" type="text" icon="el-icon-arrow-left" @click="goBack">返回</el-button>
          <span style="font-weight: 600; font-size: 18px;">{{ headTitle }}</span>
        </div>

        <div class="right-menu" style="display: flex; align-items: center; gap: 15px;">

          <el-dropdown>
            <el-button type="primary">
              {{ userInfo.username }}<el-icon class="el-icon--right"><arrow-down /></el-icon>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="toUserInfo">个人信息</el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>



        </div>
      </el-header>

      <el-main style="padding: 20px; position: relative;">
        <el-loading :loading="loading" fullscreen lock text="加载中...">
          <router-view />
        </el-loading>
      </el-main>
    </el-container>
  </el-container>
</template>


<script setup>
import { ref, onMounted, watch } from 'vue'
import { logoutService, userInfoService } from '@/api/login.js'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from "element-plus";
import { useTokenStore } from '@/stores/token.js'
import { ArrowDown } from '@element-plus/icons-vue'
const router = useRouter()
const route = useRoute()
//调用useTokenStore得到转态
const tokenStore = useTokenStore();

// 响应式数据
const defAct = ref('1')
const menuActived = ref('1')
const userInfo = ref({})
const headTitle = ref('分类管理')
const goBackFlag = ref(false)
const loading = ref(false)
const timer = ref(null)

const menuList = ref([])

const toUserInfo = () => {
  router.push('/profile');
}
const getUser = async () => {
  let result = await userInfoService();
  console.log(result);
  if (result.code == 200) {
    userInfo.value = result.data;
    tokenStore.setUserInfo(result.data)
    const role = result.data.isRole
    let routes = router.options.routes;
    let childrenRoutes = routes[1].children;
    console.log(role);
    console.log(childrenRoutes)
    // 根据角色筛选菜单
    if (role === 1) {
      // 普通用户只保留仪表盘 和 信息管理
      menuList.value = childrenRoutes.filter(item =>
        item.name === '仪表盘' || item.name === '机位管理' || item.name === '交流室'
      );
    } else {
      // 管理员显示所有
      menuList.value = childrenRoutes;
    }
  } else {
    ElMessage.error(result.message ? result.message : '用户名获取失败!');
  }
}


//登出事件函数
const handleLogout = async () => {
  let result = await logoutService();
  if (result.code == 200) {
    tokenStore.removeToken();  //删除token
    ElMessage.success(result.message ? result.message : '退出登录！');
    router.push('/login');  //跳转到登录页面
  } else {
    ElMessage.error(result.message ? result.message : '登出失败!');
  }
}

// 方法
const logout = async () => {
  try {
    const res = await logoutApi()
    if (res.code === 1) {
      localStorage.removeItem('userInfo')
      router.push('/') // 使用vue-router导航
    }
  } catch (error) {
    console.error('登出失败:', error)
  }
}
// 每当路由变化时，自动更新 headTitle 为当前路由 name
watch(() => route.fullPath, () => {
  if (route.meta?.title) {
    headTitle.value = route.meta.title
  } else if (route.name) {
    headTitle.value = route.name
  } else {
    headTitle.value = '未命名页面'
  }
})
const goBack = () => {
  const menu = menuList.value.find(item => item.id === menuActived.value)
  menuHandle(menu, false)
}

const menuHandle = (item, goBackFlagParam) => {
  loading.value = true
  menuActived.value = item.id

  headTitle.value = item.name
  goBackFlag.value = goBackFlagParam
  // 跳转路由
  router.push(item.url).then(() => {
    closeLoading()
  }).catch(err => {
    console.error('路由跳转失败:', err)
    closeLoading()
  })
}

const closeLoading = () => {
  clearTimeout(timer.value)
  timer.value = setTimeout(() => {
    loading.value = false
  }, 1000)
}

onMounted(() => {
  getUser();


  if (route.meta?.title) {
    headTitle.value = route.meta.title
  } else if (route.name) {
    headTitle.value = route.name
  }
})


</script>

<style scoped>
/* 原有的样式可以保留在这里 */
html,
body,
#app {
  height: 100%;
  margin: 0;
  padding: 0;
}

.app {
  height: 100%;
}

.app-wrapper {
  height: 100%;
}

.el-dropdown-menu {
  z-index: 2000 !important;
}
</style>