package com.xzit.mapper;

import com.xzit.model.Student;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/14
 */
public interface StudentMapper {
    @Insert("insert into student values(null,#{name},#{age},#{gender})")
    void save(Student student);

    @Delete("delete from student where id=#{id}")
    void delete(int id);

    @Update("update student set name=#{name},age=#{age},gender=#{gender} where id=#{id}")
    void update(Student student);

    @Select("select * from student")
    List<Student> selectList();

    @Select("select * from sudent where id=#{id}")
    Student selectById(int id);
}
