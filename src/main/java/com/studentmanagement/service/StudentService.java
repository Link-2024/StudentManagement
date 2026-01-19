package com.studentmanagement.service;

import com.github.pagehelper.PageInfo;
import com.studentmanagement.entity.Student;

import java.util.List;

/**
 * 学生服务接口
 * 处理学生信息管理相关业务
 */
public interface StudentService {

    /**
     * 分页查询学生列表（支持多条件查询）
     *
     * @param pageNum   页码
     * @param pageSize  每页数量
     * @param studentNo 学号（可选）
     * @param name      姓名（可选）
     * @param className 班级（可选）
     * @param major     专业（可选）
     * @return 分页结果
     */
    PageInfo<Student> findByPage(int pageNum, int pageSize,
                                 String studentNo, String name,
                                 String className, String major);

    /**
     * 根据ID查询学生
     *
     * @param id 学生ID
     * @return 学生对象
     */
    Student findById(Long id);

    /**
     * 添加学生
     *
     * @param student 学生对象
     * @return 是否成功
     */
    boolean add(Student student);

    /**
     * 更新学生信息
     *
     * @param student 学生对象
     * @return 是否成功
     */
    boolean update(Student student);

    /**
     * 删除学生
     *
     * @param id 学生ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 检查学号是否存在
     *
     * @param studentNo 学号
     * @param excludeId 排除的ID（更新时使用）
     * @return 存在返回true
     */
    boolean checkStudentNoExists(String studentNo, Long excludeId);

    /**
     * 获取所有班级列表
     *
     * @return 班级列表
     */
    List<String> getAllClasses();

    /**
     * 获取所有专业列表
     *
     * @return 专业列表
     */
    List<String> getAllMajors();
}
