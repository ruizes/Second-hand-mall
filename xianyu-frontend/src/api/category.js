import request from '@/utils/request'

export function getCategoryList() {
  return request({
    url: '/lanmu/list',
    method: 'get'
  })
}

export function getParentCategories() {
  return request({
    url: '/lanmu/parent',
    method: 'get'
  })
}

export function getChildrenCategories(parentId) {
  return request({
    url: `/lanmu/children/${parentId}`,
    method: 'get'
  })
}

export function getCategoryTree() {
  return request({
    url: '/lanmu/tree',
    method: 'get'
  })
}

export function getCategoryDetail(id) {
  return request({
    url: `/lanmu/detail/${id}`,
    method: 'get'
  })
}
