import request from "@/utils/request.js";
export function getIos(data) {
    
    return request({
        url: '/io/getIo',
        method: 'post',
        data: data
    })
}

export function getList(data) {
    
    return request({
        url: '/io/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/io/addStockIoRecords',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/io/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/io/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/io/deleteMany',
        method: 'post',
        data: data
    })
}


// itemName, pageNum, pageSize
export function getStockByItemId(itemId, pageNum = 1, pageSize = 10) {
    return request({
        url: `/io/${itemId}`,
        method: 'get',
        params: {
            pageNum,
            pageSize
        }
    });
}

