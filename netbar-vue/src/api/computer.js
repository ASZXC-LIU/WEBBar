import request from "@/utils/request.js";
export function getComputer(data) {
    
    return request({
        url: '/computer/getComputer',
        method: 'post',
        data: data
    })
}


export function getList(data) {
    
    return request({
        url: '/computer/page',
        method: 'post',
        data: data
    })
}

export function add(data) {
    
    return request({
        url: '/computer/addComputer',
        method: 'post',
        data: data
    })
}

export function update(data) {
    
    return request({
        url: '/computer/update',
        method: 'post',
        data: data
    })
}

export function deleteOne(data) {
    
    return request({
        url: '/computer/deleteOne',
        method: 'post',
        data: data
    })
}

export function deleteMany(data) {
    
    return request({
        url: '/computer/deleteMany',
        method: 'post',
        data: data
    })
}
