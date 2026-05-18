package com.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.entity.Course;
import com.course.entity.StudentCourse;
import com.course.mapper.CourseMapper;
import com.course.mapper.StudentCourseMapper;
import com.course.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 课程服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;
    private final StudentCourseMapper studentCourseMapper;

    @Override
    public List<Course> getAvailableCourses(Long studentId) {
        // 查询学生已选课程ID列表
        LambdaQueryWrapper<StudentCourse> scWrapper = new LambdaQueryWrapper<>();
        scWrapper.eq(StudentCourse::getStudentId, studentId);
        List<StudentCourse> selectedList = studentCourseMapper.selectList(scWrapper);
        List<Long> selectedCourseIds = selectedList.stream()
                .map(StudentCourse::getCourseId)
                .collect(Collectors.toList());

        // 查询不在已选列表中的课程
        LambdaQueryWrapper<Course> courseWrapper = new LambdaQueryWrapper<>();
        if (!selectedCourseIds.isEmpty()) {
            courseWrapper.notIn(Course::getId, selectedCourseIds);
        }
        courseWrapper.orderByAsc(Course::getCourseCode);
        return courseMapper.selectList(courseWrapper);
    }

    @Override
    public List<Course> getSelectedCourses(Long studentId) {
        LambdaQueryWrapper<StudentCourse> scWrapper = new LambdaQueryWrapper<>();
        scWrapper.eq(StudentCourse::getStudentId, studentId);
        List<StudentCourse> selectedList = studentCourseMapper.selectList(scWrapper);
        List<Long> selectedCourseIds = selectedList.stream()
                .map(StudentCourse::getCourseId)
                .collect(Collectors.toList());

        if (selectedCourseIds.isEmpty()) {
            return Collections.emptyList();
        }
        return courseMapper.selectBatchIds(selectedCourseIds);
    }

    @Override
    public int getTotalCredits(Long studentId) {
        List<Course> selectedCourses = getSelectedCourses(studentId);
        return selectedCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    @Override
    @Transactional
    public void selectCourse(Long studentId, Long courseId) {
        // 检查课程是否存在
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }

        // 检查是否已满员
        if (course.getCurrentStudents() >= course.getMaxStudents()) {
            throw new RuntimeException("该课程选课人数已满，无法选课");
        }

        // 检查是否已选过
        LambdaQueryWrapper<StudentCourse> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StudentCourse::getStudentId, studentId)
               .eq(StudentCourse::getCourseId, courseId);
        if (studentCourseMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("您已选择该课程，请勿重复选课");
        }

        // 插入选课记录
        StudentCourse sc = new StudentCourse();
        sc.setStudentId(studentId);
        sc.setCourseId(courseId);
        studentCourseMapper.insert(sc);

        // 更新课程已选人数
        course.setCurrentStudents(course.getCurrentStudents() + 1);
        courseMapper.updateById(course);

        log.info("学生选课成功: studentId={}, courseId={}, courseName={}", studentId, courseId, course.getCourseName());
    }

    @Override
    public List<Course> getAllCourses() {
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Course::getCourseCode);
        return courseMapper.selectList(wrapper);
    }

    @Override
    public void addCourse(Course course) {
        // 检查课程编号是否重复
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Course::getCourseCode, course.getCourseCode());
        if (courseMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("课程编号已存在");
        }

        course.setCurrentStudents(0);
        courseMapper.insert(course);
        log.info("添加课程成功: courseCode={}, courseName={}", course.getCourseCode(), course.getCourseName());
    }
}
