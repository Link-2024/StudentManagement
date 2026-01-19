-- ========================================
-- 学生信息管理系统数据库初始化脚本
-- ========================================

-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS student_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 使用数据库
USE student_db;

-- ========================================
-- 用户表
-- ========================================
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password    VARCHAR(100) NOT NULL COMMENT '密码',
    real_name   VARCHAR(50) COMMENT '真实姓名',
    email       VARCHAR(100) COMMENT '邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='用户表';

-- ========================================
-- 学生表
-- ========================================
DROP TABLE IF EXISTS t_student;
CREATE TABLE t_student
(
    id              BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '学生ID',
    student_no      VARCHAR(50) NOT NULL UNIQUE COMMENT '学号',
    name            VARCHAR(50) NOT NULL COMMENT '姓名',
    gender          TINYINT  DEFAULT 1 COMMENT '性别：0-女，1-男',
    age             INT COMMENT '年龄',
    class_name      VARCHAR(50) COMMENT '班级',
    major           VARCHAR(50) COMMENT '专业',
    phone           VARCHAR(20) COMMENT '联系电话',
    email           VARCHAR(100) COMMENT '邮箱',
    address         VARCHAR(200) COMMENT '家庭住址',
    enrollment_date DATE COMMENT '入学日期',
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='学生表';

-- ========================================
-- 插入测试数据 - 用户
-- ========================================
INSERT INTO t_user (username, password, real_name, email)
VALUES ('admin', '123456', '管理员', 'admin@example.com'),
       ('teacher', '123456', '张老师', 'teacher@example.com');

-- ========================================
-- 插入测试数据 - 学生
-- ========================================
INSERT INTO t_student (student_no, name, gender, age, class_name, major, phone, email, address, enrollment_date)
VALUES ('2021001', '陈思远', 1, 20, '软件2101班', '软件工程', '13800138001', 'chensiyuan@example.com', '北京市海淀区',
        '2021-09-01'),
       ('2021002', '林浩然', 1, 21, '软件2101班', '软件工程', '13800138002', 'linhaoran@example.com', '上海市浦东新区',
        '2021-09-01'),
       ('2021003', '王雨萱', 0, 19, '软件2101班', '软件工程', '13800138003', 'wangyuxuan@example.com', '广州市天河区',
        '2021-09-01'),
       ('2021004', '张子轩', 1, 20, '计科2101班', '计算机科学与技术', '13800138004', 'zhangzixuan@example.com',
        '深圳市南山区', '2021-09-01'),
       ('2021005', '李诗涵', 0, 21, '计科2101班', '计算机科学与技术', '13800138005', 'lishihan@example.com',
        '杭州市西湖区', '2021-09-01'),
       ('2021006', '刘明辉', 1, 20, '计科2101班', '计算机科学与技术', '13800138006', 'liuminghui@example.com',
        '南京市鼓楼区', '2021-09-01'),
       ('2021007', '周欣怡', 0, 19, '网络2101班', '网络工程', '13800138007', 'zhouxinyi@example.com', '武汉市武昌区',
        '2021-09-01'),
       ('2021008', '杨博文', 1, 22, '网络2101班', '网络工程', '13800138008', 'yangbowen@example.com', '成都市锦江区',
        '2021-09-01'),
       ('2022001', '赵天宇', 1, 19, '软件2201班', '软件工程', '13800138009', 'zhaotianyu@example.com', '重庆市渝中区',
        '2022-09-01'),
       ('2022002', '孙雅琪', 0, 18, '软件2201班', '软件工程', '13800138010', 'sunyaqi@example.com', '天津市和平区',
        '2022-09-01'),
       ('2022003', '黄俊杰', 1, 19, '软件2201班', '软件工程', '13800138011', 'huangjunjie@example.com', '西安市雁塔区',
        '2022-09-01'),
       ('2022004', '吴佳琪', 0, 18, '数据2201班', '数据科学与大数据技术', '13800138012', 'wujiaqi@example.com',
        '苏州市姑苏区', '2022-09-01');
