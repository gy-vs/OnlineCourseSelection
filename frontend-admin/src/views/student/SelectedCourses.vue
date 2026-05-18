<template>
  <div class="page-container">
    <div class="page-card">
      <div class="page-header">
        <div class="header-title">
          <h2>已选课程</h2>
          <p>以下为您已选择的课程列表</p>
        </div>
        <div class="credits-badge" v-if="courses.length > 0">
          <span class="credits-label">总学分</span>
          <span class="credits-value">{{ totalCredits }}</span>
        </div>
      </div>
      <el-table
        v-if="courses.length > 0"
        :data="courses"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        header-cell-class-name="table-header"
      >
        <el-table-column prop="courseCode" label="课程编号" width="120" align="center" />
        <el-table-column prop="courseName" label="课程名称" min-width="160" />
        <el-table-column prop="teacherName" label="授课老师" width="120" align="center" />
        <el-table-column prop="classTime" label="上课时间" min-width="220" />
        <el-table-column prop="classLocation" label="上课地点" width="120" align="center" />
      </el-table>

      <el-empty v-if="!loading && courses.length === 0" description="暂未选择任何课程" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '../../store/user'
import { getSelectedCourses } from '../../api/course'

const userStore = useUserStore()
const courses = ref([])
const totalCredits = ref(0)
const loading = ref(false)
const user = userStore.getUser()

const fetchSelectedCourses = async () => {
  loading.value = true
  try {
    const res = await getSelectedCourses(user.id)
    courses.value = res.data.courses
    totalCredits.value = res.data.totalCredits
  } catch (e) {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

onMounted(fetchSelectedCourses)
</script>

<style lang="scss" scoped>
.page-container {
  .page-card {
    background: #fff;
    border-radius: 8px;
    padding: 24px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  }

  .page-header {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    margin-bottom: 20px;

    .header-title {
      h2 {
        font-size: 18px;
        color: #303133;
        margin-bottom: 6px;
        font-weight: 600;
      }

      p {
        font-size: 13px;
        color: #909399;
      }
    }

    .credits-badge {
      display: flex;
      flex-direction: column;
      align-items: center;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      border-radius: 10px;
      padding: 12px 24px;
      color: #fff;
      box-shadow: 0 4px 12px rgba(102, 126, 234, 0.35);

      .credits-label {
        font-size: 12px;
        opacity: 0.85;
        margin-bottom: 2px;
      }

      .credits-value {
        font-size: 28px;
        font-weight: 700;
        line-height: 1.2;
      }
    }
  }

  .empty-tip {
    padding: 40px 0 20px;
  }
}

:deep(.table-header) {
  background-color: #f5f7fa !important;
  color: #303133;
  font-weight: 600;
}
</style>
