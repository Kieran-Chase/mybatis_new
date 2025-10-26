package com.xzit.model;

import lombok.Data;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/16
 */
@Data
public class PersonQuery extends Person{
    /*private int pid;
    private String pname;
    private int page;*/
    private int did;
    private String dtype;

    //alt insert 将super的toString一起生成
    @Override
    public String toString() {
        return "PersonQuery{" +
                "did=" + did +
                ", dtype='" + dtype + '\'' +
                "} " + super.toString();
    }

    //手动添加未自动生成的toString方法
    /*public String toString(){
        StringBuffer sbf=new StringBuffer();
        sbf.append(this.getClass().getSimpleName())
                .append("(")
                .append("pid=").append(this.getPid()).append(", ")
                .append("pname=").append(this.getPname()).append(", ")
                .append("page=").append(this.getPage()).append(", ")
                .append("did=").append(did).append(", ")
                .append("dtype=").append(dtype)
                .append(")");
        return sbf.toString();

    }*/

    /*public String toString(){
        return this.getClass().getName()+"("+getPid()+","+getPname()+","+getPage()+","+did+","+dtype+")";
    }*/
}
