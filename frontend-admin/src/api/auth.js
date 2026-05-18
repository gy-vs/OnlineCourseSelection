import request from './request'

/**
 * 用户登录（密码Base64加密传输）
 */
export function login(data) {
  return request.post('/auth/login', {
    username: data.username,
    password: window.btoa(data.password),
    role: data.role
  })
}
