package com.xzit.mapper;

import com.xzit.model.Student;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/13
 */
public interface StudentMapper {
    void insert(Student student);
    void update(Student student);
    void delete(int id);
    List<Student> selectList();
    Student selectId(int id);

}
