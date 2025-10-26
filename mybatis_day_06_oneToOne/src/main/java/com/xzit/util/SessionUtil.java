package com.xzit.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public class SessionUtil {
    public static SqlSession getSession(){
        try {
            return new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
