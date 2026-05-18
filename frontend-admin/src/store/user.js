import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const user = ref(null)

  /**
   * 设置用户信息并持久化
   */
  function setUser(userData) {
    user.value = userData
    localStorage.setItem('user', JSON.stringify(userData))
  }

  /**
   * 获取用户信息，优先从内存读取，其次从localStorage恢复
   */
  function getUser() {
    if (!user.value) {
      const stored = localStorage.getItem('user')
      if (stored) {
        try {
          user.value = JSON.parse(stored)
        } catch (e) {
          localStorage.removeItem('user')
        }
      }
    }
    return user.value
  }

  /**
   * 退出登录
   */
  function logout() {
    user.value = null
    localStorage.removeItem('user')
  }

  return { user, setUser, getUser, logout }
})
