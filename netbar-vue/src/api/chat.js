import request from "@/utils/request.js";


export function getChatHistory(userId) {
    return request({
        url: `/chat/history`,
        method: 'get',
        params: {
            userId
        }
    })
}

export function saveChatMessage(data) {
    return request({
        url: `/chat/save`,
        method: 'post',
        data
    })
}