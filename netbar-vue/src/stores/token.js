import {defineStore} from "pinia"
import {ref} from 'vue'

/*
第一个参数，给状态起名，具有唯一性
第二个参数，函数，定义该状态中拥有的内容
返回一个函数，获得第二个参数中返回的内容，将来可调用此函数
*/
export const useTokenStore = defineStore('token',()=>{
    const token = ref('') //定义描述token
    const userInfo = ref({})

    const setToken = (newToken) => { //定义修改token的方法
        token.value = newToken
    }
    const removeToken = () => { //定义移除token的方法
        token.value = ''
    }

    const setUserInfo = (info) =>{
        userInfo.value = info
    }

    return {
        token,setToken,removeToken,userInfo,setUserInfo
    }
},
{
    persist: true
}
)