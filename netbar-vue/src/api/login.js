//导入request.js请求工具
import request from "@/utils/request.js";
//注册
export function register(data) {
    return request({
        url: '/register',
        headers: {
            isToken: false
        },
        method: 'post',
        data: data
    })
}

//登录
export const loginService = (username, password) => {
    const params = {
        username,
        password,
    }
    return request({
        url: '/login',
        // headers: {
        //     'Content-Type': 'application/json' // 或其他需要的类型
        // },
        method: 'post',
        data: params
    })
}

//退出
export function logoutService() {
    return request({
        url: '/logout',
        method: 'post'
    })
}

//获取用户
export function userInfoService() {
    return request({
        url: '/userInfo',
        method: 'get'
    })
}

export function userInfoServiceById(data) {
    return request({
        url: '/userInfoById',
        method: 'post',
        data: data
    })
}

export function updateUserInfo(data) {
    return request({
        url: '/update',
        method: 'post',
        data: data
    })
}
export function updateUserAuth(data) {
    return request({
        url: '/updateUserAuth',
        method: 'post',
        data: data
    })
}
export function uploadFile(data) {
  return request({
    url: '/file/upload',
    method: 'post',
    data: data,
    headers: { 'Content-Type': 'multipart/form-data' }  // 一定要加这个，文件上传需要
  })
}