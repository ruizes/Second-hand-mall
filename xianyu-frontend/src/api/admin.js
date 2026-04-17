import request from '@/utils/request'

export function getAdminUserList(params) {
  return request({
    url: '/admin/user/list',
    method: 'get',
    params
  })
}

export function getAdminUserDetail(id) {
  return request({
    url: `/admin/user/detail/${id}`,
    method: 'get'
  })
}

export function addAdminUser(data) {
  return request({
    url: '/admin/user/add',
    method: 'post',
    data
  })
}

export function updateAdminUser(id, data) {
  return request({
    url: `/admin/user/update/${id}`,
    method: 'put',
    data
  })
}

export function deleteAdminUser(id) {
  return request({
    url: `/admin/user/delete/${id}`,
    method: 'delete'
  })
}

export function getAdminCommodityList(params) {
  return request({
    url: '/admin/commodity/list',
    method: 'get',
    params
  })
}

export function getAdminCommodityDetail(id) {
  return request({
    url: `/admin/commodity/detail/${id}`,
    method: 'get'
  })
}

export function updateAdminCommodity(id, data) {
  return request({
    url: `/admin/commodity/update/${id}`,
    method: 'put',
    data
  })
}

export function updateCommodityState(id, state) {
  return request({
    url: `/admin/commodity/state/${id}`,
    method: 'put',
    params: { state }
  })
}

export function deleteAdminCommodity(id) {
  return request({
    url: `/admin/commodity/delete/${id}`,
    method: 'delete'
  })
}

export function getAdminOrderList(params) {
  return request({
    url: '/admin/order/list',
    method: 'get',
    params
  })
}

export function getAdminOrderDetail(id) {
  return request({
    url: `/admin/order/detail/${id}`,
    method: 'get'
  })
}

export function updateAdminOrder(id, data) {
  return request({
    url: `/admin/order/update/${id}`,
    method: 'put',
    data
  })
}

export function deleteAdminOrder(id) {
  return request({
    url: `/admin/order/delete/${id}`,
    method: 'delete'
  })
}

export function getAdminCategoryList() {
  return request({
    url: '/admin/lanmu/list',
    method: 'get'
  })
}

export function getAdminCategoryDetail(id) {
  return request({
    url: `/admin/lanmu/detail/${id}`,
    method: 'get'
  })
}

export function addAdminCategory(data) {
  return request({
    url: '/admin/lanmu/add',
    method: 'post',
    data
  })
}

export function updateAdminCategory(id, data) {
  return request({
    url: `/admin/lanmu/update/${id}`,
    method: 'put',
    data
  })
}

export function deleteAdminCategory(id) {
  return request({
    url: `/admin/lanmu/delete/${id}`,
    method: 'delete'
  })
}

export function getAdminRecommendList(params) {
  return request({
    url: '/admin/tuijian/list',
    method: 'get',
    params
  })
}

export function getAdminRecommendDetail(id) {
  return request({
    url: `/admin/tuijian/detail/${id}`,
    method: 'get'
  })
}

export function addAdminRecommend(data) {
  return request({
    url: '/admin/tuijian/add',
    method: 'post',
    data
  })
}

export function updateAdminRecommend(id, data) {
  return request({
    url: `/admin/tuijian/update/${id}`,
    method: 'put',
    data
  })
}

export function deleteAdminRecommend(id) {
  return request({
    url: `/admin/tuijian/delete/${id}`,
    method: 'delete'
  })
}
