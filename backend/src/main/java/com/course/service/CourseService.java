package com.course.service;

import com.course.entity.Course;

import java.util.List;

/**
 * 课程服务接口
 */
public interface CourseService {

    /**
     * 获取学生可选课程列表（未选过的课程）
     */
    List<Course> getAvailableCourses(Long studentId);

    /**
     * 获取学生已选课程列表
     */
    List<Course> getSelectedCourses(Long studentId);

    /**
     * 获取学生已选课程总学分
     */
    int getTotalCredits(Long studentId);

    /**
     * 学生选课
     */
    void selectCourse(Long studentId, Long courseId);

    /**
     * 获取所有课程（教师查看）
     */
    List<Course> getAllCourses();

    /**
     * 添加新课程
     */
    void addCourse(Course course);
}
