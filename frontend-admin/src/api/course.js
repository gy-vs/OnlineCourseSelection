import request from './request'

/**
 * 获取学生可选课程
 */
export function getAvailableCourses(studentId) {
  return request.get('/courses/available', { params: { studentId } })
}

/**
 * 获取学生已选课程
 */
export function getSelectedCourses(studentId) {
  return request.get('/courses/selected', { params: { studentId } })
}

/**
 * 学生选课
 */
export function selectCourse(studentId, courseId) {
  return request.post(`/courses/select/${courseId}`, null, { params: { studentId } })
}

/**
 * 获取所有课程（教师端）
 */
export function getAllCourses() {
  return request.get('/courses/all')
}

/**
 * 添加课程（教师端）
 */
export function addCourse(data) {
  return request.post('/courses/add', data)
}
