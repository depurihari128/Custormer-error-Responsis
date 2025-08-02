package com.example.demo.Entity;

public class Student {

    private String fistName;
    private String LastName;

    public Student() {
    }

    public Student(String fistName, String lastName) {
        this.fistName = fistName;
        this.LastName = lastName;
    }

    public String getFistName() {
        return fistName;
    }

    public void setFistName(String fistName) {
        this.fistName = fistName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "fistName='" + fistName + '\'' +
                ", LastName='" + LastName + '\'' +
                '}';
    }
}
