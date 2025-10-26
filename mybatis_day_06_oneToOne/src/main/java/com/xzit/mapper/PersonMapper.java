package com.xzit.mapper;

import com.xzit.model.Person;
import com.xzit.model.PersonQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public interface PersonMapper {
    @Insert("insert into person values(null,#{pname},#{page})")
    void insert(Person person);
    @Select("SELECT * FROM person p JOIN driverinfo d ON p.pid=d.pid")
    List<PersonQuery> selectList();

}
