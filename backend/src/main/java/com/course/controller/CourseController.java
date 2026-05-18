package com.course.controller;

import com.course.common.Result;
import com.course.dto.CourseAddRequest;
import com.course.entity.Course;
import com.course.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 课程控制器
 */
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    /**
     * 获取学生可选课程列表
     */
    @GetMapping("/available")
    public Result<List<Course>> getAvailableCourses(@RequestParam Long studentId) {
        List<Course> courses = courseService.getAvailableCourses(studentId);
        return Result.success(courses);
    }

    /**
     * 获取学生已选课程列表及总学分
     */
    @GetMapping("/selected")
    public Result<Map<String, Object>> getSelectedCourses(@RequestParam Long studentId) {
        List<Course> courses = courseService.getSelectedCourses(studentId);
        int totalCredits = courseService.getTotalCredits(studentId);
        Map<String, Object> data = new HashMap<>();
        data.put("courses", courses);
        data.put("totalCredits", totalCredits);
        return Result.success(data);
    }

    /**
     * 学生选课
     */
    @PostMapping("/select/{courseId}")
    public Result<Void> selectCourse(@RequestParam Long studentId, @PathVariable Long courseId) {
        courseService.selectCourse(studentId, courseId);
        return Result.success();
    }

    /**
     * 获取所有课程（教师端）
     */
    @GetMapping("/all")
    public Result<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return Result.success(courses);
    }

    /**
     * 添加课程（教师端）
     */
    @PostMapping("/add")
    public Result<Void> addCourse(@Valid @RequestBody CourseAddRequest request) {
        Course course = new Course();
        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setTeacherName(request.getTeacherName());
        course.setCredits(request.getCredits());
        course.setClassTime(request.getClassTime());
        course.setClassLocation(request.getClassLocation());
        course.setMaxStudents(request.getMaxStudents());
        courseService.addCourse(course);
        return Result.success();
    }
}
