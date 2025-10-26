package com.xzit.test;

import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/10
 */
public class TestUpdate {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession(true);
        Student student=new Student(1,"李白",22,"男");
        assert session != null;
        session.update("update",student);
        session.close();
    }
}
