package com.studentmanagement.controller;

import com.github.pagehelper.PageInfo;
import com.studentmanagement.entity.Student;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学生控制器
 * 处理学生信息的增删改查请求
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 学生列表页面（支持分页和多条件查询）
     *
     * @param pageNum   页码，默认第1页
     * @param pageSize  每页条数，默认10条
     * @param studentNo 学号（查询条件）
     * @param name      姓名（查询条件）
     * @param className 班级（查询条件）
     * @param major     专业（查询条件）
     * @param model     视图模型
     * @return 学生列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(required = false) String studentNo,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) String className,
                       @RequestParam(required = false) String major,
                       Model model) {
        // 分页查询
        PageInfo<Student> pageInfo = studentService.findByPage(pageNum, pageSize,
                studentNo, name, className, major);

        // 获取班级和专业列表（用于下拉筛选）
        List<String> classes = studentService.getAllClasses();
        List<String> majors = studentService.getAllMajors();

        // 将数据传递到视图
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("classes", classes);
        model.addAttribute("majors", majors);

        // 保留查询条件
        model.addAttribute("studentNo", studentNo);
        model.addAttribute("name", name);
        model.addAttribute("className", className);
        model.addAttribute("major", major);

        return "student/list";
    }

    /**
     * 显示添加学生表单
     */
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "student/form";
    }

    /**
     * 显示编辑学生表单
     *
     * @param id 学生ID
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        if (student == null) {
            return "redirect:/student/list";
        }
        model.addAttribute("student", student);
        return "student/form";
    }

    /**
     * 保存学生信息（新增或更新）
     *
     * @param student 学生对象
     * @param model   视图模型
     * @return 成功跳转列表页，失败返回表单页
     */
    @PostMapping("/save")
    public String save(Student student, Model model) {
        boolean success;
        if (student.getId() == null) {
            // 新增
            success = studentService.add(student);
        } else {
            // 更新
            success = studentService.update(student);
        }

        if (success) {
            return "redirect:/student/list";
        } else {
            model.addAttribute("error", "学号已存在，请使用其他学号");
            model.addAttribute("student", student);
            return "student/form";
        }
    }

    /**
     * 删除学生
     *
     * @param id 学生ID
     * @return 重定向到列表页
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        studentService.delete(id);
        return "redirect:/student/list";
    }

    /**
     * 查看学生详情
     *
     * @param id 学生ID
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        if (student == null) {
            return "redirect:/student/list";
        }
        model.addAttribute("student", student);
        return "student/detail";
    }
}
