package com.xzit.test;

import com.xzit.dao.StudentDao;
import com.xzit.dao.impl.StudentDaoImpl;
import com.xzit.model.Student;

import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_new
 * @date 2025/10/13
 */
public class TestDao {
    public static void main(String[] args) {
        StudentDao dao =new StudentDaoImpl();
        //显示所有数据
        //list(dao);
        //保存数据
        //save(dao);
        //更新数据
        //update(dao);
        //删除数据
        delete(dao);
    }
    public static void list(StudentDao dao){
        List<Student> list = dao.selectList();
        list.forEach(System.out::println);
    }
    public static void save(StudentDao dao){
        Student student = new Student(1,"杜甫",20,"男");
        System.out.println(dao.save(student)>0?"保存成功":"保存失败");
    }
    public static void update(StudentDao dao){
        Student student =dao.selectId(2);
        student.setName("陆游").setAge(25);
        System.out.println((dao.update(student) > 0 ? "更新成功！" :"更新失败！"));
    }
    public static void delete (StudentDao dao){
        System.out.println((dao.delete(2) > 0 ? "删除成功！" : "删除失败！"));
    }
}
