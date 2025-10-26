package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Stu;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/15
 */
public class TestInsertBatch {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        List<Stu> list=new ArrayList<>();
        list.add(new Stu(0,"李白",23,"男"));
        list.add(new Stu(0,"李贺",24,"男"));
        list.add(new Stu(0,"李商隐",13,"男"));
        list.add(new Stu(0,"杜甫",28,"女"));
        list.add(new Stu(0,"杜牧",29,"男"));
        mapper.insert(list);
        session.commit();
        session.close();
    }
}
