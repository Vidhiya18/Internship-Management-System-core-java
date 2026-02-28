package com.spk.internshipmanagementsystem.model;

public class Internship {
    int internshipId;
    String title;
    String domain;
    int startDate;
    int endDate;
    String description;
    public Internship(int internshipId,String title,String domain,int startDate,int endDate,String description){
        this.internshipId=internshipId;
        this.title=title;
        this.domain=domain;
        this.startDate=startDate;
        this.endDate=endDate;
        this.description=description;
    }
    public void displayDetails(){
        System.out.println("Internship Id: "+internshipId);
        System.out.println("Internship Title: "+title);
        System.out.println("Internship Domain: "+domain);
        System.out.println("Internship Start Date: "+startDate);
        System.out.println("Internship End Date: "+endDate);
        System.out.println("Internship Description: "+description);
    }
    public void updateInternship(int newstartDate,int newendDate){
        this.startDate=newstartDate;
        this.endDate=newendDate;
        System.out.println("Internship details Updated Successfully!");
    }
}
