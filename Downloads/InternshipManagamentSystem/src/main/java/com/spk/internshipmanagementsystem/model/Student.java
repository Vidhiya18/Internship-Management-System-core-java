package com.spk.internshipmanagementsystem.model;

public class Student {
    int name;
    int studentId;
    String email;
    int age;
    String college;
    String department;
    int phoneNumber;
    int status;

    public Student(int name, int studentId, String email, int age, String college, String department, int phoneNumber, int status) {
        this.name = name;
        this.studentId = studentId;
        this.email = email;
        this.age = age;
        this.college = college;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.status = status;
    }
    public void applyInternship() {
        System.out.println("Student " + name + " is applying internship");
    }
    public void viewTask() {
        System.out.println("Student " + name + " is viewing task");
    }
    public void updateTaskStatus() {
        System.out.println("Student " + name + " is updating task status");
    }
}

