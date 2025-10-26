package com.xzit.test;

import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/13
 */
public class TestSelectId {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        Student student=session.selectOne("selectById",1);
        System.out.println(student);
        session.close();
    }
}
