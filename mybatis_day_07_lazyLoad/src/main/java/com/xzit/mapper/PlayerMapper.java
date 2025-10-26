package com.xzit.mapper;

import com.xzit.model.Player;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
public interface PlayerMapper {
    Player selectId(int pid);
    List<Player> selectList();
    List<Player> selectByTid(int tid);
}
