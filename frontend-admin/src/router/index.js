import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/student',
    component: () => import('../components/AppLayout.vue'),
    redirect: '/student/available',
    children: [
      {
        path: 'available',
        name: 'AvailableCourses',
        component: () => import('../views/student/AvailableCourses.vue')
      },
      {
        path: 'selected',
        name: 'SelectedCourses',
        component: () => import('../views/student/SelectedCourses.vue')
      }
    ]
  },
  {
    path: '/teacher',
    component: () => import('../components/AppLayout.vue'),
    redirect: '/teacher/courses',
    children: [
      {
        path: 'courses',
        name: 'CourseList',
        component: () => import('../views/teacher/CourseList.vue')
      },
      {
        path: 'add',
        name: 'AddCourse',
        component: () => import('../views/teacher/AddCourse.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：未登录则跳转到登录页
router.beforeEach((to, from, next) => {
  const userStr = localStorage.getItem('user')
  if (to.path !== '/login' && !userStr) {
    next('/login')
  } else {
    next()
  }
})

export default router
