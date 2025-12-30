import { createRouter, createWebHistory } from 'vue-router'

// import WelcomeVue from '@/views/welcome.vue'
import IndexVue from '@/views/index.vue'
import IorecordsVue from '@/components/storage/iorecords/index.vue'
import StorageVue from '@/components/storage/index.vue'
import MainVue from '@/components/main/index.vue'
import ChatVue from '@/components/chat/index.vue'
import ItemVue from '@/components/item/index.vue'
import TypeVue from '@/components/storage/types/index.vue'
import VendorsVue from '@/components/storage/vendors/index.vue'
import StorageLayout from '@/components/storage/layout.vue'
import ComLayOut from '@/components/computer/comLayOut.vue'
import ComIndex from '@/components/computer/index.vue'
import ComRecord from '@/components/computer/record.vue'
import { useTokenStore } from '@/stores/token.js'



const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        { path: '/login', name: 'login', hidden: true, component: () => import('../views/login.vue') },
        {
            path: '/',
            component: () => import('../views/index.vue'),
            redirect: '/main',
            children: [
                { path: '/main', hidden: false, component: MainVue, name: '仪表盘' },
                {
                    path: '/computer', hidden: false, component: ComLayOut, name: '机位管理',
                    children: [
                        { path: 'index', hidden: false, component: ComIndex, name: '机位信息' },
                        { path: 'record', hidden: false, component: ComRecord, name: '上机记录' },
                    ]
                },
                { path: '/item', hidden: false, component: ItemVue, name: '商品列表' },
                {
                    path: '/storage', hidden: false, component: StorageLayout, name: '信息管理',
                    children: [
                        { path: 'info', hidden: false, component: StorageVue, name: '仓库信息' },
                        { path: 'types', hidden: false, component: TypeVue, name: '类型信息' },
                        { path: 'vendors', hidden: false, component: VendorsVue, name: '供应商信息' },
                        { path: 'iorecords', hidden: false, component: IorecordsVue, name: '出/入库记录' },
                    ]
                },

                { path: '/chat', hidden: false, component: ChatVue, name: '交流室' },
            ]
        },
        {
            path: '/profile',
            name: 'UserProfile',
            component: () => import('../views/UserProfile.vue'),
        },

    ],
})
router.beforeEach((to, from, next) => {

    const tokenStore = useTokenStore();
    const role = tokenStore.userInfo.isRole;

    // 白名单页面
    const whiteList = ['/login','/profile'];

    if (whiteList.includes(to.path)) {
        return next();
    }

    // 普通用户不能访问非允许的路径
    if (role === 1) {
        const allowedPaths = ['/main', '/computer', '/computer/index', '/computer/record', '/chat'];
        if (!allowedPaths.includes(to.path)) {
            return next('/main'); // 重定向到仪表盘
        }
    }

    next();
});


export default router
