import request from '@/utils/request'

export function getRecommendList() {
  return request({
    url: '/tuijian/list',
    method: 'get'
  })
}

export function getRecentRecommend(limit = 12) {
  return request({
    url: '/tuijian/recent',
    method: 'get',
    params: { limit }
  })
}

export function getRecommendDetail(id) {
  return request({
    url: `/tuijian/detail/${id}`,
    method: 'get'
  })
}
