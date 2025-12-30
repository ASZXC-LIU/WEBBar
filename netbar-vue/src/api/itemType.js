import request from "@/utils/request.js";
export function getItemTypes(data) {
    
    return request({
        url: '/itemType/getItemTypes',
        method: 'post',
        data: data
    })
}


export function getList(data) {
    
    return request({
        url: '/itemType/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/itemType/addItemType',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/itemType/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/itemType/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/itemType/deleteMany',
        method: 'post',
        data: data
    })
}
