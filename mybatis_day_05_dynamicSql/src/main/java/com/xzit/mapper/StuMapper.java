package com.xzit.mapper;

import com.xzit.model.Stu;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public interface StuMapper {
    @Select("<script>" +
            "select * from student" +
            "<where>" +
            "<if test=\"name!=null and name!=''\">" +
            "and name like #{name}" +
            "</if>" +
            "<if test=\"age !=null and age!=0\">" +
            "and age=#{age}" +
            "</if>" +
            "</where>" +
            "</script>")
    List<Stu> selectCondition(Stu stu);
}
