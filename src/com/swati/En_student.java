package com.swati;

class Candidate
{
    private int rollNo;
    private String name;
    private String course;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getCourse() {
        return course;
    }
}

public class En_student {
    public static void main(String[] args) {
    	Candidate s = new Candidate();

        s.setRollNo(330);
        s.setName("Swati");
        s.setCourse("CSE");

        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Name: " + s.getName());
        System.out.println("Course: " + s.getCourse());
    }
}