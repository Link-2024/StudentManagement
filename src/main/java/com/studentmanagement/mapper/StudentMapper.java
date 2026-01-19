package com.studentmanagement.mapper;

import com.studentmanagement.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生Mapper接口
 * 处理学生相关的数据库操作
 */
@Mapper
public interface StudentMapper {

    /**
     * 查询所有学生（支持多条件查询）
     *
     * @param studentNo 学号（模糊查询）
     * @param name      姓名（模糊查询）
     * @param className 班级（精确查询）
     * @param major     专业（精确查询）
     * @return 学生列表
     */
    List<Student> findByCondition(@Param("studentNo") String studentNo,
                                  @Param("name") String name,
                                  @Param("className") String className,
                                  @Param("major") String major);

    /**
     * 根据ID查询学生
     *
     * @param id 学生ID
     * @return 学生对象
     */
    Student findById(@Param("id") Long id);

    /**
     * 根据学号查询学生
     *
     * @param studentNo 学号
     * @return 学生对象
     */
    Student findByStudentNo(@Param("studentNo") String studentNo);

    /**
     * 插入学生
     *
     * @param student 学生对象
     * @return 影响行数
     */
    int insert(Student student);

    /**
     * 更新学生信息
     *
     * @param student 学生对象
     * @return 影响行数
     */
    int update(Student student);

    /**
     * 根据ID删除学生
     *
     * @param id 学生ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 查询所有班级（去重）
     *
     * @return 班级列表
     */
    List<String> findAllClasses();

    /**
     * 查询所有专业（去重）
     *
     * @return 专业列表
     */
    List<String> findAllMajors();
}
