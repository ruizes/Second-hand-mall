import request from '@/utils/request'

export function getCommodityList(params) {
  return request({
    url: '/commodity/list',
    method: 'get',
    params
  })
}

export function searchCommodity(params) {
  return request({
    url: '/commodity/search',
    method: 'get',
    params
  })
}

export function getCommodityByLanMuId(params) {
  return request({
    url: `/commodity/lanmu/${params.lanMuId}`,
    method: 'get',
    params: {
      pageNum: params.pageNum,
      pageSize: params.pageSize
    }
  })
}

export function getCommodityDetail(id) {
  return request({
    url: `/commodity/detail/${id}`,
    method: 'get'
  })
}

export function getMyCommodity(params) {
  return request({
    url: '/commodity/my',
    method: 'get',
    params
  })
}

export function publishCommodity(data) {
  return request({
    url: '/commodity/publish',
    method: 'post',
    data
  })
}

export function updateCommodity(id, data) {
  return request({
    url: `/commodity/update/${id}`,
    method: 'put',
    data
  })
}

export function deleteCommodity(id) {
  return request({
    url: `/commodity/delete/${id}`,
    method: 'delete'
  })
}

export function uploadImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/commodity/upload',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

export function getRecentCommodity(limit = 6) {
  return request({
    url: '/commodity/recent',
    method: 'get',
    params: { limit }
  })
}
