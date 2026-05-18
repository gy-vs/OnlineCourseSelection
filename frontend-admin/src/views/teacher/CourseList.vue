<template>
  <div class="page-container">
    <div class="page-card">
      <div class="page-header">
        <div class="header-title">
          <h2>课程列表</h2>
          <p>查看所有课程的选课情况</p>
        </div>
        <el-button type="primary" @click="router.push('/teacher/add')">
          <el-icon><CirclePlus /></el-icon>
          添加新课程
        </el-button>
      </div>
      <el-table
        :data="courses"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        empty-text="暂无课程数据"
        header-cell-class-name="table-header"
      >
        <el-table-column prop="courseCode" label="课程编码" width="110" align="center" />
        <el-table-column prop="courseName" label="课程名称" min-width="140" />
        <el-table-column prop="teacherName" label="授课老师" width="110" align="center" />
        <el-table-column prop="credits" label="学分" width="70" align="center" />
        <el-table-column prop="classTime" label="上课时间" min-width="200" />
        <el-table-column prop="classLocation" label="上课地点" width="110" align="center" />
        <el-table-column prop="maxStudents" label="限制人数" width="100" align="center" />
        <el-table-column label="已选人数" width="100" align="center">
          <template #default="{ row }">
            <el-tag
              :type="row.currentStudents >= row.maxStudents ? 'danger' : (row.currentStudents > 0 ? 'warning' : 'success')"
              size="small"
              effect="plain"
            >
              {{ row.currentStudents }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getAllCourses } from '../../api/course'

const router = useRouter()
const courses = ref([])
const loading = ref(false)

const fetchCourses = async () => {
  loading.value = true
  try {
    const res = await getAllCourses()
    courses.value = res.data
  } catch (e) {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

onMounted(fetchCourses)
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
    align-items: center;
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
  }
}

:deep(.table-header) {
  background-color: #f5f7fa !important;
  color: #303133;
  font-weight: 600;
}
</style>
