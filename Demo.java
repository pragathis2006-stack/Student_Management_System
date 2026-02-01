package test;

import bean.Student;
import exception.StudentDoesntExist;
import service.StudentManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) throws  StudentDoesntExist {
        List<Integer>m1=new ArrayList<>();
        List<Integer>m2=new ArrayList<>();
        List<Integer> m3=new ArrayList<>();
        m3.add(100);
        m3.add(100);
        m3.add(100);
        m3.add(100);
        m3.add(100);
        m2.add(100); m2.add(90); m2.add(80); m2.add(70); m2.add(60);
        m1.add(100);m1.add(60);m1.add(70);m1.add(80);m1.add(90);
        Student std1 = new Student(12,"vasanth","thanjavur","maths", m1);
        Student std2 = new Student(13,"anand","mannai","mahts",m2);
        Student std3 = new Student(14,"aravinth","thrichy","cs",m3);
        StudentManagementSystem sm = new StudentManagementSystem();
        sm.addStudent(std1);
        sm.addStudent(std2);
        sm.deleteStudent(12);
        sm.updateStudent(13,std3);
        sm.findTopper();
        sm.listStudents();
    }
}
