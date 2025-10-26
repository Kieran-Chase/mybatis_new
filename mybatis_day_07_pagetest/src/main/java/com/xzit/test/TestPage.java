package com.xzit.test;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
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
public class TestPage {
    public static void main(String[] args) throws IOException {
        SqlSession session=new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        StudentMapper mapper = session.getMapper(StudentMapper.class);
        PageHelper.startPage(1,3);
        List<Student> students = mapper.selectList();
        PageInfo<Student> page=new PageInfo<> (students);
        List<Student> list=page.getList();
        list.forEach(System.out::println);
        session.close();
    }
    //pageNum,pageSize的算法
    //z=5
    //x=(当前页-1)*z
    //limit 6,3
}
