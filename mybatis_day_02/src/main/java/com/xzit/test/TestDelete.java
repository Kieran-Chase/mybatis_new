package com.xzit.test;

import com.xzit.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/10
 */
public class TestDelete {
    public static void main(String[] args) {
        SqlSession session= SessionUtil.getSession(true);
        //session.delete("delete",9);
        //session.delete("deleteByName","郑十");
        //session.delete("deleteByLikeName","吴");
        session.delete("deleteByLikeName1","七");
        session.close();
    }
}
