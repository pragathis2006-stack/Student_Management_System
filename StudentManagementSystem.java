package service;

import bean.Student;
import utility.StudentMgmtInterface;
import exception.*;

import java.util.ArrayList;
import java.util.List;

public class StudentManagementSystem implements StudentMgmtInterface {
    List<Student> al=new ArrayList<>();
    public boolean addStudent(Student s){
        if(al.size()>=10)
        {
            return false;
        }
        else {
            al.add(s);
            return true;
        }
    }
    public boolean deleteStudent(long rollNo) throws StudentDoesntExist
    {
    for(Student k:al)
    if(k.getRollNo()==rollNo)
    {
        al.remove(al.indexOf(k));
        return true;
    }
        throw new StudentDoesntExist(" student does not exit ");
    }

   public  void listStudents(){
        for(Student k : al)
       System.out.println(k);
   }
    public boolean updateStudent(long rollNo, Student std) throws StudentDoesntExist{
        for(Student k:al)
            if(k.getRollNo()==rollNo){
                int x=al.indexOf(k);
                al.set(x,std);
                return true;
            }
                throw new StudentDoesntExist("student does not exit");

    }


    public Student findTopper() {
        int grt = -1, index = 0;
        for (Student k : al) {
            int s = 0;
            for (Integer m1 : k.getMark())
                s = s + m1;
            if (s > grt) {
                grt = s;
                index = al.indexOf(k);
            }

        }
        return al.get(index);
    }





}




