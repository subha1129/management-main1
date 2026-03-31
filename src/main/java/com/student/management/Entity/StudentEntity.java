package com.student.management.Entity;


import jakarta.persistence.*;

@Entity
@Table(name="student_management")
public class StudentEntity {
    @Id
    @GeneratedValue
    private int id;
    @Column(name = "studentName")
    private String name;
    private float percentage;
    private String department;

    public StudentEntity() {
    }

    public StudentEntity(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "StudentEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", percentage=" + percentage +
                ", dept='" + department + '\'' +
                '}';
    }
}
