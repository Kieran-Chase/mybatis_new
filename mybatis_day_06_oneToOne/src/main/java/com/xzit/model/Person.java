package com.xzit.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private int pid;
    private String pname;
    private int page;
}
