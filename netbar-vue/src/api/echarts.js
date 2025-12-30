import request from "@/utils/request.js";
export function trend(data) {
    
    return request({
        url: '/common/trend',
        method: 'post',
        data: data
    })
}

export function fetchTypePie() {
    return request({
        url: '/common/typePie',
        method: 'post'
    })
}

export function getStockAlerts() {
  return request({
    url: '/common/stockAlerts',
    method: 'get',
  })
}
export function getSummary() {
  return request({
    url: '/common/summary',
    method: 'get',
  })
}


