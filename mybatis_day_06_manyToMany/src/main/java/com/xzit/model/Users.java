package com.xzit.model;

import lombok.Data;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/20
 */
@Data
public class Users {
    private int uid;
    private String uname;
    private String pwd;
    private List<Role> roles;
}
