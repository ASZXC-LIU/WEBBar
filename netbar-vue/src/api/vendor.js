
import request from "@/utils/request.js";
export function getVendors(data) {
    
    return request({
        url: '/vendors/getVendors',
        method: 'post',
        data: data
    })
}

export function getList(data) {
    
    return request({
        url: '/vendors/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/vendors/addVendors',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/vendors/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/vendors/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/vendors/deleteMany',
        method: 'post',
        data: data
    })
}




