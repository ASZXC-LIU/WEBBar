import './assets/main.scss'

import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import permissionDirective from '@/directives/permission'

const app = createApp(App)
const pinia = createPinia()
// const persist = createPersistedState()

pinia.use(piniaPluginPersistedstate)
// app.use(createPinia())
app.use(pinia)
app.use(router)
app.use(ElementPlus)

app.directive('permission', permissionDirective) // 注册全局指令

app.mount('#app')
