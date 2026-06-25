package com.edu.homework.config;

import com.edu.homework.entity.*;
import com.edu.homework.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final DepartmentRepository departmentRepository;
    private final MajorRepository majorRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final CourseMajorRepository courseMajorRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final AnnouncementRepository announcementRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (departmentRepository.count() > 0) return;

        // ========== Departments ==========
        Department cs = createDept("计算机学院", "CS", "计算机科学与技术学院");
        Department se = createDept("软件学院", "SE", "软件工程学院");
        Department is = createDept("信息学院", "IS", "信息科学与技术学院");
        Department ai = createDept("人工智能学院", "AI", "人工智能与数据科学学院");

        // ========== Majors ==========
        Major csMajor = createMajor("计算机科学与技术", "CS101", cs, "计算机科学与技术专业");
        Major dsMajor = createMajor("数据科学与大数据技术", "DS201", cs, "数据科学专业");
        Major seMajor = createMajor("软件工程", "SE301", se, "软件工程专业");
        Major iotMajor = createMajor("物联网工程", "IOT401", is, "物联网工程专业");
        Major aiMajor = createMajor("人工智能", "AI501", ai, "人工智能专业");

        String pwd = passwordEncoder.encode("123456");

        // ========== Admin ==========
        User admin = createUser("admin", pwd, "系统管理员", Role.ADMIN, null, null, "M");

        // ========== Teachers ==========
        User t1 = createUser("zhangsan", pwd, "张三", Role.TEACHER, null, cs, "M");
        User t2 = createUser("lisi", pwd, "李四", Role.TEACHER, null, cs, "F");
        User t3 = createUser("wangwu", pwd, "王五", Role.TEACHER, null, se, "M");
        User t4 = createUser("zhaoliu", pwd, "赵六", Role.TEACHER, null, ai, "M");
        User t5 = createUser("sunqi", pwd, "孙七", Role.TEACHER, null, is, "F");

        // ========== Students ==========
        User s1 = createUser("stu01", pwd, "陈小明", Role.STUDENT, csMajor, cs, "M");
        User s2 = createUser("stu02", pwd, "李小红", Role.STUDENT, csMajor, cs, "F");
        User s3 = createUser("stu03", pwd, "张伟", Role.STUDENT, csMajor, cs, "M");
        User s4 = createUser("stu04", pwd, "刘洋", Role.STUDENT, dsMajor, cs, "M");
        User s5 = createUser("stu05", pwd, "王芳", Role.STUDENT, dsMajor, cs, "F");
        User s6 = createUser("stu06", pwd, "赵强", Role.STUDENT, seMajor, se, "M");
        User s7 = createUser("stu07", pwd, "周敏", Role.STUDENT, seMajor, se, "F");
        User s8 = createUser("stu08", pwd, "吴涛", Role.STUDENT, iotMajor, is, "M");
        User s9 = createUser("stu09", pwd, "郑丽", Role.STUDENT, iotMajor, is, "F");
        User s10 = createUser("stu10", pwd, "钱枫", Role.STUDENT, aiMajor, ai, "M");
        User s11 = createUser("stu11", pwd, "孙悦", Role.STUDENT, aiMajor, ai, "F");
        User s12 = createUser("stu12", pwd, "黄磊", Role.STUDENT, csMajor, cs, "M");
        User s13 = createUser("stu13", pwd, "林晨", Role.STUDENT, seMajor, se, "M");
        User s14 = createUser("stu14", pwd, "何雪", Role.STUDENT, dsMajor, cs, "F");

        // ========== Courses ==========
        Course c1 = createCourse("Java程序设计", "CS001", t1, cs, "2024-2025-2", "Java面向对象程序设计课程");
        Course c2 = createCourse("数据结构与算法", "CS002", t2, cs, "2024-2025-2", "数据结构与算法分析");
        Course c3 = createCourse("数据库原理", "CS003", t1, cs, "2024-2025-2", "数据库系统原理与应用");
        Course c4 = createCourse("软件工程导论", "SE001", t3, se, "2024-2025-2", "软件工程基础理论与实践");
        Course c5 = createCourse("机器学习", "AI001", t4, ai, "2024-2025-2", "机器学习算法与应用");
        Course c6 = createCourse("计算机网络", "IS001", t5, is, "2024-2025-2", "计算机网络原理");
        Course c7 = createCourse("操作系统", "CS004", t2, cs, "2024-2025-2", "操作系统原理与设计");
        Course c8 = createCourse("Python编程", "DS001", t4, cs, "2024-2025-2", "Python数据分析与处理");

        // ========== Course-Major associations ==========
        linkCourseMajor(c1, csMajor);
        linkCourseMajor(c1, dsMajor);
        linkCourseMajor(c2, csMajor);
        linkCourseMajor(c2, dsMajor);
        linkCourseMajor(c2, seMajor);
        linkCourseMajor(c3, csMajor);
        linkCourseMajor(c3, dsMajor);
        linkCourseMajor(c4, seMajor);
        linkCourseMajor(c5, aiMajor);
        linkCourseMajor(c5, csMajor);
        linkCourseMajor(c5, dsMajor);
        linkCourseMajor(c6, iotMajor);
        linkCourseMajor(c6, csMajor);
        linkCourseMajor(c7, csMajor);
        linkCourseMajor(c7, seMajor);
        linkCourseMajor(c8, dsMajor);
        linkCourseMajor(c8, aiMajor);

        // ========== Assignments ==========
        Assignment a1 = createAssignment("Java基础语法练习", "编写一个学生信息管理系统，包含基本的CRUD操作", c1, t1,
                LocalDateTime.of(2025, 4, 15, 23, 59), 100);
        Assignment a2 = createAssignment("面向对象编程实践", "实现一个图书管理系统，运用封装、继承、多态特性", c1, t1,
                LocalDateTime.of(2025, 5, 1, 23, 59), 100);
        Assignment a3 = createAssignment("链表操作练习", "实现单链表的各种操作：插入、删除、反转等", c2, t2,
                LocalDateTime.of(2025, 4, 20, 23, 59), 100);
        Assignment a4 = createAssignment("排序算法实现", "实现快速排序、归并排序、堆排序三种算法并对比性能", c2, t2,
                LocalDateTime.of(2025, 5, 10, 23, 59), 100);
        Assignment a5 = createAssignment("SQL查询练习", "使用SQL完成复杂查询，包括多表连接、子查询、聚合函数", c3, t1,
                LocalDateTime.of(2025, 4, 25, 23, 59), 100);
        Assignment a6 = createAssignment("需求文档撰写", "为一款在线教学平台撰写软件需求规格说明书", c4, t3,
                LocalDateTime.of(2025, 4, 30, 23, 59), 100);
        Assignment a7 = createAssignment("线性回归实现", "使用Python实现线性回归算法并在数据集上验证", c5, t4,
                LocalDateTime.of(2025, 5, 5, 23, 59), 100);
        Assignment a8 = createAssignment("TCP协议分析", "分析TCP三次握手和四次挥手过程，使用Wireshark抓包验证", c6, t5,
                LocalDateTime.of(2025, 4, 18, 23, 59), 100);
        Assignment a9 = createAssignment("进程调度模拟", "模拟实现FCFS、SJF、RR等进程调度算法", c7, t2,
                LocalDateTime.of(2025, 5, 15, 23, 59), 100);
        Assignment a10 = createAssignment("Pandas数据分析", "使用Pandas对给定数据集进行清洗和分析", c8, t4,
                LocalDateTime.of(2025, 4, 28, 23, 59), 100);

        // ========== Submissions ==========
        createSubmission(a1, s1, "已完成学生信息管理系统，包含添加、删除、修改、查询功能", null, LocalDateTime.of(2025, 4, 14, 20, 30), Submission.Status.GRADED, 92, "代码结构清晰，功能完整", t1);
        createSubmission(a1, s2, "实现了基本CRUD操作，界面友好", null, LocalDateTime.of(2025, 4, 15, 22, 30), Submission.Status.GRADED, 88, "实现良好，注意异常处理", t1);
        createSubmission(a1, s3, "完成了系统开发，功能完善", null, LocalDateTime.of(2025, 4, 16, 10, 0), Submission.Status.LATE, 75, "延期提交，扣5分", t1);
        createSubmission(a2, s1, "实现了图书管理系统，使用了继承和多态", null, LocalDateTime.of(2025, 4, 30, 18, 0), Submission.Status.SUBMITTED, null, null, null);
        createSubmission(a3, s1, "完成了所有链表操作，包含测试用例", null, LocalDateTime.of(2025, 4, 19, 21, 0), Submission.Status.GRADED, 95, "优秀！所有功能正确", t2);
        createSubmission(a3, s2, "实现了基本链表操作", null, LocalDateTime.of(2025, 4, 20, 20, 0), Submission.Status.GRADED, 85, "实现正确，可增加更多测试", t2);
        createSubmission(a3, s12, "完成了链表的各种操作实现", null, LocalDateTime.of(2025, 4, 20, 22, 0), Submission.Status.GRADED, 90, "代码质量很好", t2);
        createSubmission(a5, s4, "完成了所有SQL查询练习", null, LocalDateTime.of(2025, 4, 24, 19, 30), Submission.Status.GRADED, 98, "全部正确，非常出色", t1);
        createSubmission(a5, s5, "大部分查询已完成", null, LocalDateTime.of(2025, 4, 25, 20, 0), Submission.Status.GRADED, 82, "个别查询可优化", t1);
        createSubmission(a8, s8, "使用Wireshark完成了TCP抓包分析", null, LocalDateTime.of(2025, 4, 18, 22, 0), Submission.Status.GRADED, 91, "分析到位，截图清晰", t5);

        // ========== Announcements ==========
        createAnnouncement("课程大纲已发布", "各位同学，本学期Java程序设计课程大纲已发布在课程资料中，请及时查看。", c1, t1);
        createAnnouncement("第一次作业提醒", "第一次作业截止日期为4月15日，请同学们按时提交。", c1, t1);
        createAnnouncement("数据结构实验安排", "本周五下午的实验课改到逸夫楼302机房。", c2, t2);
        createAnnouncement("期中考试通知", "数据库原理课程期中考试定于第10周进行，请做好准备。", c3, t1);
        createAnnouncement("机器学习课程资源", "已上传scikit-learn教程资料，请同学们下载学习。", c5, t4);
        createAnnouncement("全校公告", "本学期教学评估将于第16周开始，请各位老师和同学关注。", null, t1);
    }

    private Department createDept(String name, String code, String desc) {
        Department d = new Department();
        d.setName(name);
        d.setCode(code);
        d.setDescription(desc);
        return departmentRepository.save(d);
    }

    private Major createMajor(String name, String code, Department dept, String desc) {
        Major m = new Major();
        m.setName(name);
        m.setCode(code);
        m.setDepartment(dept);
        m.setDescription(desc);
        return majorRepository.save(m);
    }

    private User createUser(String username, String password, String realName, Role role, Major major, Department dept, String gender) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setRealName(realName);
        u.setRole(role);
        u.setMajor(major);
        u.setDepartment(dept);
        u.setGender(gender);
        u.setEmail(username + "@edu.cn");
        return userRepository.save(u);
    }

    private Course createCourse(String name, String code, User teacher, Department dept, String semester, String desc) {
        Course c = new Course();
        c.setName(name);
        c.setCode(code);
        c.setTeacher(teacher);
        c.setDepartment(dept);
        c.setSemester(semester);
        c.setDescription(desc);
        return courseRepository.save(c);
    }

    private void linkCourseMajor(Course course, Major major) {
        CourseMajor cm = new CourseMajor();
        cm.setCourse(course);
        cm.setMajor(major);
        courseMajorRepository.save(cm);
    }

    private Assignment createAssignment(String title, String desc, Course course, User teacher, LocalDateTime deadline, int maxScore) {
        Assignment a = new Assignment();
        a.setTitle(title);
        a.setDescription(desc);
        a.setCourse(course);
        a.setTeacher(teacher);
        a.setDeadline(deadline);
        a.setMaxScore(maxScore);
        return assignmentRepository.save(a);
    }

    private void createSubmission(Assignment assignment, User student, String content, String attachmentUrl,
                                   LocalDateTime submitTime, Submission.Status status, Integer score,
                                   String feedback, User gradedBy) {
        Submission s = new Submission();
        s.setAssignment(assignment);
        s.setStudent(student);
        s.setContent(content);
        s.setAttachmentUrl(attachmentUrl);
        s.setSubmitTime(submitTime);
        s.setStatus(status);
        s.setScore(score);
        s.setFeedback(feedback);
        s.setGradedBy(gradedBy);
        s.setGradedAt(score != null ? submitTime.plusDays(2) : null);
        submissionRepository.save(s);
    }

    private void createAnnouncement(String title, String content, Course course, User teacher) {
        Announcement a = new Announcement();
        a.setTitle(title);
        a.setContent(content);
        a.setCourse(course);
        a.setTeacher(teacher);
        announcementRepository.save(a);
    }
}
