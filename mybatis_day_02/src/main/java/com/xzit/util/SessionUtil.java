package com.xzit.util;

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
public class SessionUtil {
    public static SqlSession getSession(){
        try {
            return new SqlSessionFactoryBuilder().build(
                    Resources.getResourceAsStream("SqlMapConfig.xml")).openSession();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static SqlSession getSession(boolean autoCommit){
        try {
            return new SqlSessionFactoryBuilder().build(
                    Resources.getResourceAsStream("SqlMapConfig.xml")).openSession(autoCommit);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
