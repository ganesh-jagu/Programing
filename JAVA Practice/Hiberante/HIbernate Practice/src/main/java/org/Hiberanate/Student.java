package org.Hiberanate;

import jakarta.persistence.*;


@Entity
@Table(name = "Vidyarthi")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int stu_Id;
    private StuName name;
    @Column(name = "Gmail")
    private String stu_Mail;
    private int stu_marks;

    public int getStu_Id() {
        return stu_Id;
    }

    public void setStu_Id(int stu_Id) {
        this.stu_Id = stu_Id;
    }

    public StuName getName() {
        return name;
    }

    public void setName(StuName name) {
        this.name = name;
    }

    public String getStu_Mail() {
        return stu_Mail;
    }

    public void setStu_Mail(String stu_Mail) {
        this.stu_Mail = stu_Mail;
    }

    public int getStu_marks() {
        return stu_marks;
    }

    public void setStu_marks(int stu_marks) {
        this.stu_marks = stu_marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stu_Id=" + stu_Id +
                ", name=" + name +
                ", stu_Mail='" + stu_Mail + '\'' +
                ", stu_marks=" + stu_marks +
                '}';
    }
}
