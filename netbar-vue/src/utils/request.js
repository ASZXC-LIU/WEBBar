//定制请求的实例

import axios from 'axios'; // 引入 axios
import { ElMessage } from "element-plus"; // 引入 Element UI 的提示组件
import { useTokenStore } from '@/stores/token.js'; // 引入 pinia 中封装的 token 仓库
import router from '@/router'; // 引入 vue-router，用于跳转页面
import JSONBIG from 'json-bigint'; // 用于处理大整数 ID（避免丢失精度）


//定义变量baseURL，记录URL请求的公共前缀
const baseURL = '/api'
axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
axios.defaults.transformResponse = [
    function (data) {
        const jsonBig = JSONBIG({
            storeAsString: true
        })
        // 这里提前处理返回的数据
        return jsonBig.parse(data)
    }
]

const instance = axios.create({ baseURL })//用 axios.create() 创建一个的请求实例，不污染全局 axios 对象。

//添加请求拦截器每次发请求，都会先执行这个拦截器
//目的是为了如果本地 pinia 里有 token，就自动加在请求头 Authorization 上
//如果没有 token，也没关系，只是访问受限接口时会 401
instance.interceptors.request.use(
    (config) => {
        console.log("**************")
        let tokenStore = useTokenStore();
        if (tokenStore.token) {
            config.headers.Authorization = tokenStore.token
        }
        return config
    },
    (err) => {
        Promise.reject(err)
    }
)

//添加响应拦截器
instance.interceptors.response.use(
    result => {
        if (result.data.code == 200) {
            console.log("@@@@@@@@@@")
            return result.data;
        }
        //否则，本次操作失败
        ElMessage.error(result.msg || '服务异常');
        return Promise.reject(result.data); //异步的状态转化成失败的状态
    },
    err => {
        if(err.response.status==401){
            ElMessage.error('请先登录！');
            router.push('/login')
        }else{
            ElMessage.error('服务异常');
        }        
        return Promise.reject(err); //异步的状态转化成失败的状态
    }
)

export default instance;