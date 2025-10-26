package com.xzit.test;

import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/13
 */
public class TestSelectCondition {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        Student student=new Student();
        student.setGender("男").setAge(20);
        List<Student> list = session.selectList("selectByCondition", student);
        list.forEach(System.out::println);
        session.close();
    }
}
