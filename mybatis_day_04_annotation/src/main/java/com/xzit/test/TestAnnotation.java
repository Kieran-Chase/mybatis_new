package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;

/**
@author Kieran_Chase
@project mybatis_new
@date 2025/10/14
*/public class TestAnnotation {
    public static void main(String[] args) throws IOException {
        SqlSession session=new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("SqlMapConfig.xml")).openSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        List<Student>list=mapper.selectList();
        list.forEach(System.out::println);
        session.close();
    }
}
