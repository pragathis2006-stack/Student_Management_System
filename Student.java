package bean;

import java.util.List;

public class Student {
    private long rollNo;
    private String name;
    private String address;
    private String subject;
    private List<Integer> mark;

    public Student(long rollNo, String name, String address, String subject, List<Integer> mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.address = address;
        this.subject = subject;
        this.mark = mark;
    }

    public long getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getSubject() {
        return subject;
    }

    public List<Integer> getMark() {
        return mark;
    }

    public void setRollNo(long rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setMark(List<Integer> mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", subject='" + subject + '\'' +
                ", mark=" + mark +
                '}';
    }
}
