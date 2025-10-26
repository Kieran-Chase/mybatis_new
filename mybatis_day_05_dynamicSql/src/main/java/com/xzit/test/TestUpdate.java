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
public class TestUpdate {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        Student student = new Student();
        student.setName("立白");
        student.setId(1);
        mapper.update(student);
        session.commit();
        session.close();
    }
}
