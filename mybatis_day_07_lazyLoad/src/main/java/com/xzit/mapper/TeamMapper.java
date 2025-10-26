package com.xzit.mapper;

import com.xzit.model.Team;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public interface TeamMapper {
    Team selectById(int tid);
    List<Team> selectList();
}
