
import request from "@/utils/request.js";

export function getItems(data) {
    
    return request({
        url: '/item/getItems',
        method: 'post',
        data: data
    })
}

export function getItemList(data) {
    
    return request({
        url: '/item/page',
        method: 'post',
        data: data
    })
}

export function updateItem(data) {
    
    return request({
        url: '/item/update',
        method: 'post',
        data: data
    })
}
export function getItemById(data) {
    
    return request({
        url: '/item/getItemById',
        method: 'post',
        data: data
    })
}

export function getItemByName(data) {
    
    return request({
        url: '/item/getItemByName',
        method: 'post',
        data: data
    })
}



export function deleteItems(data) {
    
    return request({
        url: '/item/deleteItems',
        method: 'post',
        data: data
    })
}

export function deleteItem(data) {
    
    return request({
        url: '/item/deleteItem',
        method: 'post',
        data: data
    })
}

export function addItem(data) {
    
    return request({
        url: '/item/add',
        method: 'post',
        data: data
    })
}

export function comboStatusByStatus(data) {
    
    return request({
        url: '/item/comboStatusByStatus',
        method: 'post',
        data: data
    })
}

export function comboStatusByStatu(data) {
    
    return request({
        url: '/item/comboStatusByStatu',
        method: 'post',
        data: data
    })
}