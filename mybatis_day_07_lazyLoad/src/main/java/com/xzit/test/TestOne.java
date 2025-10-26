package com.xzit.test;

import com.xzit.mapper.PlayerMapper;
import com.xzit.model.Player;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public class TestOne {
    public static void main(String[] args) throws IOException {
        SqlSession session=new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        PlayerMapper mapper=session.getMapper(PlayerMapper.class);
        Player player=mapper.selectId(1);
        System.out.println(player);
        session.close();
    }
}
