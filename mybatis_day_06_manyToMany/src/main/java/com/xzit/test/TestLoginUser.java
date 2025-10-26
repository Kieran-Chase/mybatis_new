package com.xzit.test;

import com.xzit.mapper.UsersMapper;
import com.xzit.model.Role;
import com.xzit.model.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/21
 */
public class TestLoginUser {
    public static void main(String[] args) throws IOException {
        SqlSession session =new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsReader("SqlMapConfig.xml")).openSession();
        UsersMapper mapper=session.getMapper(UsersMapper.class);
        Users u=new Users();
        Scanner scanner=new Scanner(System.in);
        System.out.println("请登录系统");
        u.setUname(scanner.next());
        u.setPwd(scanner.next());
        Users user=mapper.login(u);
        if(user==null){
            System.out.println("登录失败");
        }else{
            System.out.println("欢迎用户"+user.getUname());
            System.out.println("您的角色是：");
            List<Role> list=user.getRoles();
            for (Role role : list) {
                System.out.println(role.getRname());
            }
        }

        session.close();
    }
}
