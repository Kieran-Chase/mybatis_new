package com.xzit.test;

import com.xzit.mapper.TeamMapper;
import com.xzit.model.Player;
import com.xzit.model.Team;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;
import java.util.ResourceBundle;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/20
 */
public class Test {
    public static void main(String[] args) throws IOException {
        SqlSession session =new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        TeamMapper teamMap=session.getMapper(TeamMapper.class);
        List<Team> teams=teamMap.selectList();
        teams.forEach(System.out::println);
        session.close();
       // Player xx = new Player().setPid(111).setPname("xx");/
       // Player xxx = Player.builder().tid(111).pname("xxx").build();
    }
}
