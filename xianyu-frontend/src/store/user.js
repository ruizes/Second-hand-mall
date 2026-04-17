import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { getUserInfo, logout } from '@/api/user'

export const useUserStore = defineStore('user', () => {
  const userInfo = ref(null)
  const token = ref(localStorage.getItem('token') || '')

  const isLoggedIn = computed(() => !!token.value)
  const isAdmin = computed(() => userInfo.value?.admin || false)
  const username = computed(() => userInfo.value?.username || '')
  const userId = computed(() => userInfo.value?.id || null)

  function setToken(newToken) {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  function setUserInfo(info) {
    userInfo.value = info
    localStorage.setItem('userInfo', JSON.stringify(info))
  }

  function clearToken() {
    token.value = ''
    localStorage.removeItem('token')
  }

  function clearUserInfo() {
    userInfo.value = null
    localStorage.removeItem('userInfo')
  }

  async function fetchUserInfo() {
    try {
      const res = await getUserInfo()
      userInfo.value = res.data
      localStorage.setItem('userInfo', JSON.stringify(res.data))
      return res.data
    } catch (error) {
      clearToken()
      clearUserInfo()
      throw error
    }
  }

  async function doLogout() {
    try {
      await logout()
    } catch (error) {
      console.error('退出登录失败:', error)
    } finally {
      clearToken()
      clearUserInfo()
    }
  }

  function initFromStorage() {
    const storedUserInfo = localStorage.getItem('userInfo')
    if (storedUserInfo) {
      try {
        userInfo.value = JSON.parse(storedUserInfo)
      } catch (e) {
        console.error('解析用户信息失败:', e)
      }
    }
  }

  return {
    userInfo,
    token,
    isLoggedIn,
    isAdmin,
    username,
    userId,
    setToken,
    setUserInfo,
    clearToken,
    clearUserInfo,
    fetchUserInfo,
    doLogout,
    initFromStorage
  }
})
