package com.course.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 添加课程请求
 */
@Data
public class CourseAddRequest {

    @NotBlank(message = "课程编号不能为空")
    private String courseCode;

    @NotBlank(message = "课程名称不能为空")
    private String courseName;

    @NotBlank(message = "教师姓名不能为空")
    private String teacherName;

    @NotNull(message = "学分不能为空")
    @Min(value = 1, message = "学分最小为1")
    private Integer credits;

    @NotBlank(message = "上课时间不能为空")
    private String classTime;

    @NotBlank(message = "上课地点不能为空")
    private String classLocation;

    @NotNull(message = "限制人数不能为空")
    @Min(value = 1, message = "限制人数最小为1")
    private Integer maxStudents;
}
