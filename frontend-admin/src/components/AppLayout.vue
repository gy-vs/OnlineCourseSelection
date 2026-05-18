<template>
  <el-container class="layout-container">
    <el-header class="layout-header">
      <div class="header-left">
        <el-icon
          class="collapse-btn"
          :size="20"
          color="#fff"
          @click="isCollapse = !isCollapse"
        >
          <Fold v-if="!isCollapse" />
          <Expand v-else />
        </el-icon>
        <h1 v-show="!isMobile">在线选课系统</h1>
      </div>
      <div class="header-right">
        <el-icon color="#fff"><User /></el-icon>
        <span class="user-info" v-show="!isMobile">{{ user?.name }}（{{ user?.role === 'STUDENT' ? '学生' : '教师' }}）</span>
        <el-button type="danger" plain size="small" class="logout-btn" @click="handleLogout">
          退出登录
        </el-button>
      </div>
    </el-header>
    <el-container class="layout-body">
      <el-aside :width="isCollapse ? '64px' : '200px'" class="layout-aside">
        <el-menu
          :default-active="route.path"
          router
          class="aside-menu"
          active-text-color="#667eea"
          :collapse="isCollapse"
        >
          <template v-if="user?.role === 'STUDENT'">
            <el-menu-item index="/student/available">
              <el-icon><Notebook /></el-icon>
              <template #title>可选课程</template>
            </el-menu-item>
            <el-menu-item index="/student/selected">
              <el-icon><Finished /></el-icon>
              <template #title>已选课程</template>
            </el-menu-item>
          </template>
          <template v-else>
            <el-menu-item index="/teacher/courses">
              <el-icon><Notebook /></el-icon>
              <template #title>课程管理</template>
            </el-menu-item>
            <el-menu-item index="/teacher/add">
              <el-icon><CirclePlus /></el-icon>
              <template #title>添加课程</template>
            </el-menu-item>
          </template>
        </el-menu>
      </el-aside>
      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '../store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const user = computed(() => userStore.getUser())
const isCollapse = ref(false)
const windowWidth = ref(window.innerWidth)
const isMobile = computed(() => windowWidth.value < 768)

const handleResize = () => {
  windowWidth.value = window.innerWidth
  if (windowWidth.value < 768) {
    isCollapse.value = true
  }
}

onMounted(() => {
  window.addEventListener('resize', handleResize)
  handleResize()
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style lang="scss" scoped>
.layout-container {
  height: 100vh;
  overflow: hidden;
}

.layout-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  padding: 0 24px;
  height: 56px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  z-index: 100;

  .header-left {
    display: flex;
    align-items: center;
    gap: 10px;

    .collapse-btn {
      cursor: pointer;
      padding: 4px;
      border-radius: 4px;
      transition: background 0.2s;

      &:hover {
        background: rgba(255, 255, 255, 0.2);
      }
    }

    h1 {
      font-size: 18px;
      font-weight: 600;
      letter-spacing: 1px;
      white-space: nowrap;
    }
  }

  .header-right {
    display: flex;
    align-items: center;
    gap: 8px;

    .user-info {
      font-size: 14px;
      margin-right: 8px;
      white-space: nowrap;
    }

    .logout-btn {
      background: rgba(255, 255, 255, 0.15);
      border-color: rgba(255, 255, 255, 0.4);
      color: #fff;

      &:hover {
        background: rgba(255, 255, 255, 0.3);
        border-color: #fff;
      }
    }
  }
}

.layout-body {
  height: calc(100vh - 56px);
  overflow: hidden;
}

.layout-aside {
  background: #fff;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.04);
  border-right: 1px solid #f0f0f0;
  overflow: hidden;
  transition: width 0.3s;

  .aside-menu {
    border-right: none;
    height: 100%;
    padding-top: 8px;
    overflow-x: hidden;

    &:not(.el-menu--collapse) {
      width: 200px;
    }
  }
}

.layout-main {
  background: #f0f2f5;
  padding: 24px;
  overflow-y: auto;
  overflow-x: hidden;
}

@media (max-width: 768px) {
  .layout-header {
    padding: 0 12px;
  }

  .layout-main {
    padding: 16px;
  }
}
</style>
