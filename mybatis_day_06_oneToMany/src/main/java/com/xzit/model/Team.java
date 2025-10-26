package com.xzit.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/20
 */
@Data
@Accessors(chain=true)
public class Team {
    private int tid;
    private String tname;
    private List<Player> players;
}
