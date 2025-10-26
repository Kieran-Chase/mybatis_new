package com.xzit.mapper;

import com.xzit.model.Student;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public interface StudentMapper {
    @Select("select * from student")
    List<Student> selectList();
}
