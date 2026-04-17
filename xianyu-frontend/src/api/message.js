import request from '@/utils/request'

export function getMessageByCommodityId(commodityId) {
  return request({
    url: `/message/commodity/${commodityId}`,
    method: 'get'
  })
}

export function addMessage(data) {
  return request({
    url: '/message/add',
    method: 'post',
    data
  })
}

export function deleteMessage(id) {
  return request({
    url: `/message/delete/${id}`,
    method: 'delete'
  })
}
