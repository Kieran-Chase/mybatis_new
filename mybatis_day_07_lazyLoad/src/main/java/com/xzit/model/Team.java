package com.xzit.model;

import lombok.Data;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/24
 */
@Data
public class Team {
    private int tid;
    private String tname;
    private List<Player> players;
}
