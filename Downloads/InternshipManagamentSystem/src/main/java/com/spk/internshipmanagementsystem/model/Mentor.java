package com.spk.internshipmanagementsystem.model;

public class Mentor {
    int mentorId;
    String name;
    String email;
    int age;
    String expertise;
    int phoneNumber;
    public Mentor(int mentorId,String name,String email,int age,String expertise,int phoneNumber){
        this.mentorId=mentorId;
        this.name=name;
        this.email=email;
        this.age=age;
        this.expertise=expertise;
        this.phoneNumber=phoneNumber;
    }
    public void assignTask(){
        System.out.println("Mentor " + name + " is assigned a task");
    }
    public void reviewTask(){
        System.out.println("Mentor " + name + " is reviewed a task");
    }
    public void giveFeedback(){
        System.out.println("Mentor " + name + " is giving a feedback");
    }

}
