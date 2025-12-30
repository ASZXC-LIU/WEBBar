
import request from "@/utils/request.js";
export function getStorages(data) {
    
    return request({
        url: '/storages/getStorages',
        method: 'post',
        data: data
    })
}

export function getList(data) {
    
    return request({
        url: '/storages/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/storages/addStorages',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/storages/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/storages/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/storages/deleteMany',
        method: 'post',
        data: data
    })
}




