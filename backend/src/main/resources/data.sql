INSERT IGNORE INTO sys_user (id, username, password, role, name) VALUES
(1, 'student1', '123456', 'STUDENT', '张三'),
(2, 'student2', '123456', 'STUDENT', '李四'),
(3, 'teacher1', '123456', 'TEACHER', '王教授');

INSERT IGNORE INTO course (id, course_code, course_name, teacher_name, credits, class_time, class_location, max_students, current_students) VALUES
(1, 'CS101', '计算机导论', '王教授', 3, '周一第1-2节, 周三第3-4节', 'A101教室', 50, 0),
(2, 'CS102', '数据结构', '王教授', 4, '周二第1-2节, 周四第3-4节', 'B202教室', 45, 0),
(3, 'CS103', 'Java程序设计', '李教授', 3, '周一第5-6节, 周五第1-2节', 'C303教室', 2, 0),
(4, 'MATH101', '高等数学', '赵教授', 5, '周一第3-4节, 周三第1-2节', 'D404教室', 60, 0),
(5, 'ENG101', '大学英语', '张教授', 2, '周二第5-6节, 周四第7-8节', 'E505教室', 55, 0);
