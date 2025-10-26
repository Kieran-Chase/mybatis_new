package com.xzit.test;

import com.xzit.model.Student;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new1
 * @date 2025/10/9
 */
public class TestQuery {
    public static void main(String[] args) throws IOException {
        InputStream inputStream= Resources.getResourceAsStream("SqlMapConfig.xml");
        SqlSessionFactoryBuilder builder =new SqlSessionFactoryBuilder();
        SqlSessionFactory factory=builder.build(inputStream);
        SqlSession session=factory.openSession();
        List<Student> list = session.selectList("selectAll");
        /*list.forEach(stu->System.out.println(stu));//Lambda表达式写法*/
        for(Student student:list){
            System.out.println(student);
        }
        session.close();
    }
}
