import { useTokenStore } from '@/stores/token'

export default {
    mounted(el, binding) {
        const tokenStore = useTokenStore()
        const userRole = tokenStore.userInfo?.isRole

        // binding.value 是你传进来的权限码（比如 'admin'）
        if (binding.value === 'admin' && userRole !== 0) {
            // 不是管理员，移除元素
            el.parentNode && el.parentNode.removeChild(el)
        }

       
    }
}
