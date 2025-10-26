package com.xzit.test;

import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/12
 */
public class TestSelectList {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        List<Student> list=session.selectList("selectList");
        list.forEach(System.out::println);
        session.close();
    }
}
