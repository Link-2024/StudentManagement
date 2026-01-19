package com.studentmanagement.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.studentmanagement.entity.Student;
import com.studentmanagement.mapper.StudentMapper;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生服务实现类
 */
@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    /**
     * 分页查询学生列表（支持多条件查询）
     * 使用PageHelper实现分页
     */
    @Override
    public PageInfo<Student> findByPage(int pageNum, int pageSize,
                                        String studentNo, String name,
                                        String className, String major) {
        // 开启分页
        PageHelper.startPage(pageNum, pageSize);
        // 执行查询
        List<Student> list = studentMapper.findByCondition(studentNo, name, className, major);
        // 封装分页结果
        return new PageInfo<>(list);
    }

    /**
     * 根据ID查询学生
     */
    @Override
    public Student findById(Long id) {
        return studentMapper.findById(id);
    }

    /**
     * 添加学生
     */
    @Override
    public boolean add(Student student) {
        // 检查学号是否已存在
        if (checkStudentNoExists(student.getStudentNo(), null)) {
            return false;
        }
        return studentMapper.insert(student) > 0;
    }

    /**
     * 更新学生信息
     */
    @Override
    public boolean update(Student student) {
        // 检查学号是否与其他学生重复
        if (checkStudentNoExists(student.getStudentNo(), student.getId())) {
            return false;
        }
        return studentMapper.update(student) > 0;
    }

    /**
     * 删除学生
     */
    @Override
    public boolean delete(Long id) {
        return studentMapper.deleteById(id) > 0;
    }

    /**
     * 检查学号是否存在
     *
     * @param studentNo 学号
     * @param excludeId 排除的ID（更新时排除自身）
     * @return 存在返回true
     */
    @Override
    public boolean checkStudentNoExists(String studentNo, Long excludeId) {
        Student existing = studentMapper.findByStudentNo(studentNo);
        if (existing == null) {
            return false;
        }
        // 如果是更新操作，排除自身
        if (excludeId != null && existing.getId().equals(excludeId)) {
            return false;
        }
        return true;
    }

    /**
     * 获取所有班级列表
     */
    @Override
    public List<String> getAllClasses() {
        return studentMapper.findAllClasses();
    }

    /**
     * 获取所有专业列表
     */
    @Override
    public List<String> getAllMajors() {
        return studentMapper.findAllMajors();
    }
}
