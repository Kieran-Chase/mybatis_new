package com.xzit.test;

import com.xzit.mapper.UsersMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/21
 */
public class TestDelete {
    public static void main(String[] args) throws IOException {
        SqlSession session =new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsStream("SqlMapConfig.xml")).openSession();
        UsersMapper mapper =session.getMapper(UsersMapper.class);
        /*mapper.delete(3);*/
        /*mapper.deleteUid(1);*/
        session.commit();
        session.close();

    }
}
