package com.xzit.test;

import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/9
 */
public class TestInsertAndGetId {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession(true);
        Student student=new Student();
        student.setName("郑十").setAge(20).setGender("男");
        /*Student stu1=new Student(0,"梁八",30,"男");*/
        session.insert("insertAndGetId",student);

    }
}
