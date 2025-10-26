package com.xzit.test;

import com.xzit.mapper.StudentMapper;
import com.xzit.model.Student;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.Arrays;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/15
 */
public class TestForEachDelete {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        //以数组形式删除
        /*int [] ids=new int[]{1,4};
        mapper.deleteCheck(ids);*/
        //以集合形式删除
        List<Integer> ids= Arrays.asList(12,13);
        mapper.deleteCheckList(ids);
        session.commit();
        session.close();
    }
}
