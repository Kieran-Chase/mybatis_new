package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/15
 */
public class TestChoose {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        Student student = new Student();
        student.setName("王%");
        student.setGender("男");
        student.setAge(24);
        List<Student> list=mapper.selectConditionChoose(student);
        list.forEach(System.out::println);
        session.close();
    }
}
