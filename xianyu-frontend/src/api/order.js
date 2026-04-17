import request from '@/utils/request'

export function getMyOrders(params) {
  return request({
    url: '/order/my',
    method: 'get',
    params
  })
}

export function getMySoldOrders(params) {
  return request({
    url: '/order/my/sold',
    method: 'get',
    params
  })
}

export function getOrderDetail(id) {
  return request({
    url: `/order/detail/${id}`,
    method: 'get'
  })
}

export function createOrder(data) {
  return request({
    url: '/order/create',
    method: 'post',
    data
  })
}

export function payOrder(id) {
  return request({
    url: `/order/pay/${id}`,
    method: 'put'
  })
}

export function shipOrder(id, data) {
  return request({
    url: `/order/ship/${id}`,
    method: 'put',
    data
  })
}

export function receiveOrder(id) {
  return request({
    url: `/order/receive/${id}`,
    method: 'put'
  })
}

export function getRecentOrders(limit = 3) {
  return request({
    url: '/order/recent',
    method: 'get',
    params: { limit }
  })
}
