package com.xzit.mapper;

import com.xzit.model.Users;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/20
 */
public interface UsersMapper {
    List<Users> selectList();
    Users login(Users user);
    void delete(int rid);
    void deleteUid(int uid);
}
