package com.xzit.mapper;

import com.xzit.model.DriverInfo;
import org.apache.ibatis.annotations.Insert;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
public interface DriverInfoMapper {
    @Insert("insert into driverinfo values(null,#{dtype},#{pid})")
    void insert(DriverInfo info);
}
