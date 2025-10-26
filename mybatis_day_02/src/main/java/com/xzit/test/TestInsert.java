package com.xzit.test;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/9
 */
public class TestInsert {
    public static void main(String[] args) throws IOException {
        InputStream inputStream= Resources.getResourceAsStream("SqlMapConfig.xml");
        SqlSessionFactoryBuilder builder=new SqlSessionFactoryBuilder();
        SqlSessionFactory factory=builder.build(inputStream);
        SqlSession session=factory.openSession();
        int i = session.insert("insert");
        session.commit();
        session.close();
        System.out.println(i);
    }
}
