<template>
  <div class="page-container">
    <div class="page-card">
      <div class="page-header">
        <h2>添加新课程</h2>
        <p>请填写课程信息，所有字段均为必填</p>
      </div>
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
        class="course-form"
        @keyup.enter="handleSubmit"
      >
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="课程编号" prop="courseCode">
              <el-input v-model="form.courseCode" placeholder="请输入课程编号" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课程名称" prop="courseName">
              <el-input v-model="form.courseName" placeholder="请输入课程名称" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="教师姓名" prop="teacherName">
              <el-input v-model="form.teacherName" placeholder="请输入教师姓名" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学分" prop="credits">
              <el-input-number v-model="form.credits" :min="1" :max="10" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="上课时间1" prop="classTime1">
              <el-input v-model="form.classTime1" placeholder="例：周一第1-2节" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="上课时间2" prop="classTime2">
              <el-input v-model="form.classTime2" placeholder="例：周三第3-4节" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="上课地点" prop="classLocation">
              <el-input v-model="form.classLocation" placeholder="请输入上课地点" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="限制人数" prop="maxStudents">
              <el-input-number v-model="form.maxStudents" :min="1" :max="500" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item class="form-actions">
          <el-button type="primary" :loading="loading" @click="handleSubmit">
            提 交
          </el-button>
          <el-button @click="handleBack">
            返 回
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { addCourse } from '../../api/course'

const router = useRouter()
const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  courseCode: '',
  courseName: '',
  teacherName: '',
  credits: 3,
  classTime1: '',
  classTime2: '',
  classLocation: '',
  maxStudents: 50
})

const rules = {
  courseCode: [{ required: true, message: '课程编号不能为空', trigger: 'blur' }],
  courseName: [{ required: true, message: '课程名称不能为空', trigger: 'blur' }],
  teacherName: [{ required: true, message: '教师姓名不能为空', trigger: 'blur' }],
  credits: [{ required: true, message: '学分不能为空', trigger: 'change' }],
  classTime1: [{ required: true, message: '上课时间1不能为空', trigger: 'blur' }],
  classTime2: [{ required: true, message: '上课时间2不能为空', trigger: 'blur' }],
  classLocation: [{ required: true, message: '上课地点不能为空', trigger: 'blur' }],
  maxStudents: [{ required: true, message: '限制人数不能为空', trigger: 'change' }]
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    await addCourse({
      courseCode: form.courseCode,
      courseName: form.courseName,
      teacherName: form.teacherName,
      credits: form.credits,
      classTime: `${form.classTime1}, ${form.classTime2}`,
      classLocation: form.classLocation,
      maxStudents: form.maxStudents
    })
    ElMessage.success('课程添加成功')
    router.push('/teacher/courses')
  } catch (e) {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

const handleBack = () => {
  router.push('/teacher/courses')
}
</script>

<style lang="scss" scoped>
.page-container {
  .page-card {
    background: #fff;
    border-radius: 8px;
    padding: 24px 32px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  }

  .page-header {
    margin-bottom: 24px;
    padding-bottom: 16px;
    border-bottom: 1px solid #f0f0f0;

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

  .course-form {
    margin-top: 8px;
  }

  .form-actions {
    margin-top: 16px;
    padding-top: 16px;
    border-top: 1px solid #f0f0f0;
  }
}
</style>
