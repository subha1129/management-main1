package com.student.management.Entity;


import jakarta.persistence.*;

@Entity
@Table(name="studentdatabase")
public class StudentEntity {
    @Id
    @GeneratedValue
    private int id;
    @Column(name = "studentName")
    private String name;
    private float percentage;
    private String dept;

    public StudentEntity() {
    }

    public StudentEntity(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    @Override
    public String toString() {
        return "StudentEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", percentage=" + percentage +
                ", dept='" + dept + '\'' +
                '}';
    }
}
