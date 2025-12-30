import request from "@/utils/request.js";
export function getRecord(data) {
    
    return request({
        url: '/record/getRecord',
        method: 'post',
        data: data
    })
}


export function getList(data) {
    
    return request({
        url: '/record/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/record/addRecord',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/record/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/record/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/record/deleteMany',
        method: 'post',
        data: data
    })
}
