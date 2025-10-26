package com.xzit.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain=true)
public class Stu {
    private int id;
    private String name;
    private int age;
    private String gender;
}
