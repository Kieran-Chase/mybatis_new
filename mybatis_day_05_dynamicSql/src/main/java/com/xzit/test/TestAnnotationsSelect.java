package com.xzit.test;

import com.xzit.mapper.StuMapper;
import com.xzit.model.Stu;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public class TestAnnotationsSelect {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StuMapper mapper = session.getMapper(StuMapper.class);
        Stu stu=new Stu();
        stu.setName("李%").setAge(26);
        List<Stu> list=mapper.selectCondition(stu);
        list.forEach(System.out::println);
        session.close();
    }
}
