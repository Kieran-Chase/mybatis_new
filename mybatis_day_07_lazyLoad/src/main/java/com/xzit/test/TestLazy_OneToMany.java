package com.xzit.test;

import com.xzit.mapper.PlayerMapper;
import com.xzit.mapper.TeamMapper;
import com.xzit.model.Player;
import com.xzit.model.Team;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public class TestLazy_OneToMany {
    public static void main(String[] args) throws IOException {
        SqlSession session=new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        TeamMapper mapper=session.getMapper(TeamMapper.class);
        List<Team> teams=mapper.selectList();
        for(Team team:teams){
            System.out.println(team);
            List<Player> players=team.getPlayers();
            for(Player player:players){
                System.out.println(player);
            }
        }
        session.close();
    }
}
