package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import com.xzit.model.StudentExample;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public class TestSelect {
    public static void main(String[] args) throws IOException {
        SqlSession session=new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        StudentExample example=new StudentExample();
        example.createCriteria().andNameLike("%李%");
        List<Student> list=mapper.selectByExample(example);
        list.forEach(System.out::println);
        //Student student=mapper.selectByPrimaryKey(5);
        //System.out.println(student);
        session.close();
    }
}
