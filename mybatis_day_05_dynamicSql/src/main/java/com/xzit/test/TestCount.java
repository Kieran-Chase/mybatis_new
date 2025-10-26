package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public class TestCount {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        Student student = new Student();
        student.setName("李%");
        long c=mapper.count(student);
        System.out.println("总记录数："+c);
        session.close();
    }
}
