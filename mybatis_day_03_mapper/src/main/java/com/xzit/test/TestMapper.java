package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/14
 */
public class TestMapper {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        //自动生成当前接口的代理实现类
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        //执行保存
        /*mapper.insert(new Student(0,"李贺",22,"男"));
        session.commit();*/
        //执行更新
        /*mapper.update(new Student(1,"立白",33,"男"));
        session.commit();*/
        //查询一条数据
        /*System.out.println(mapper.selectId(1));*/
        //执行删除一条数据的操作
        mapper.delete(11);
        session.commit();
        //执行查询全部
        //List<Student> list=mapper.selectList();
        //list.forEach(System.out::println);
        session.close();
    }
}
