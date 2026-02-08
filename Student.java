package Student_Managment_System;

public class Student {

    private int RollNumber;
    private String name;
    private int age;
    private double Marks;
    private String department;

    public Student(int RollNumber, String name, int age, double Marks, String department) {
        this.RollNumber = RollNumber;
        this.name = name;
        this.age = age;
        this.Marks = Marks;
        this.department = department;
    }

    
    //getters

    public int getRollNumber() {
        return RollNumber;
    }
    public String getname() {
        return name;

    }

    public int getage() {
        return age;
    }

    public double getMarks() {
        return Marks;
    }

    public String getdepartment() {
        return department;
    }
    
    //setters

    public void setRollNumber(int RollNumber) {
        this.RollNumber = RollNumber;
    }

    public void setname(String name) {
        this.name = name;
    }
    public void setage(int age) {
        this.age = age;
    }
    public void setMarks(double Marks) {
        if  (Marks >= 0 && Marks <= 100) {
        this.Marks = Marks;
        }
    }
    public void setdepartment(String department) {
        this.department = department;
    }




    public void displayInfo() {
        System.out.println("Name: " + name + "    Age: " + age + "    Marks: " + Marks + "    Department: " + department);
        
    }

}