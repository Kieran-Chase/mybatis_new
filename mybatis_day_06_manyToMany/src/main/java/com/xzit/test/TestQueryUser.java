package com.xzit.test;

import com.xzit.mapper.UsersMapper;
import com.xzit.model.Role;
import com.xzit.model.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import javax.xml.transform.Source;
import java.io.IOException;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/21
 */
public class TestQueryUser {
    public static void main(String[] args) throws IOException {
        SqlSession session =new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        UsersMapper mapper=session.getMapper(UsersMapper.class);
        List<Users> list = mapper.selectList();
        for (Users user:list){
            System.out.println(user.getUname()+"\t"+user.getPwd());
            List<Role> roles=user.getRoles();
            System.out.println("具有的就角色");
            for (Role  role:roles){
                System.out.println("\t\t"+role.getRname());
            }
        }
        session.close();
    }
}
