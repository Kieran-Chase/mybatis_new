package com.xzit.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/20
 */
@Data
@Accessors(chain = true)
public class Player {

    private Integer pid;
    private String pname;
    private Integer tid;


}
