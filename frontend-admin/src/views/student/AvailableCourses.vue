<template>
  <div class="page-container">
    <div class="page-card">
      <div class="page-header">
        <div class="header-title">
          <h2>可选课程</h2>
          <p>以下为您尚未选择的课程，可对未满员课程进行选课操作</p>
        </div>
      </div>
      <el-table
        :data="courses"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        empty-text="暂无可选课程"
        header-cell-class-name="table-header"
      >
        <el-table-column prop="courseCode" label="课程编号" width="110" align="center" />
        <el-table-column prop="courseName" label="课程名称" min-width="140" />
        <el-table-column prop="teacherName" label="授课老师" width="110" align="center" />
        <el-table-column prop="credits" label="学分" width="70" align="center" />
        <el-table-column prop="classTime" label="上课时间" min-width="200" />
        <el-table-column prop="classLocation" label="上课地点" width="110" align="center" />
        <el-table-column label="选课人数" width="110" align="center">
          <template #default="{ row }">
            <span :class="{ 'text-full': row.currentStudents >= row.maxStudents }">
              {{ row.currentStudents }} / {{ row.maxStudents }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" align="center" fixed="right">
          <template #default="{ row }">
            <el-button
              type="primary"
              size="small"
              :disabled="row.currentStudents >= row.maxStudents"
              :loading="selectingId === row.id"
              @click="handleSelect(row)"
            >
              {{ row.currentStudents >= row.maxStudents ? '已满' : '选课' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../../store/user'
import { getAvailableCourses, selectCourse } from '../../api/course'

const router = useRouter()
const userStore = useUserStore()
const courses = ref([])
const loading = ref(false)
const selectingId = ref(null)
const user = userStore.getUser()

const fetchCourses = async () => {
  loading.value = true
  try {
    const res = await getAvailableCourses(user.id)
    courses.value = res.data
  } catch (e) {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

const handleSelect = async (row) => {
  selectingId.value = row.id
  try {
    await selectCourse(user.id, row.id)
    ElMessage.success(`成功选择课程：${row.courseName}`)
    // 选课成功后跳转到已选课程页面
    router.push('/student/selected')
  } catch (e) {
    // 选课失败，提示信息已在拦截器中处理
  } finally {
    selectingId.value = null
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

  .text-full {
    color: #f56c6c;
    font-weight: 600;
  }
}

:deep(.table-header) {
  background-color: #f5f7fa !important;
  color: #303133;
  font-weight: 600;
}
</style>
