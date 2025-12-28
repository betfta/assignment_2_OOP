package models;

import interfaces.IStudy;
import interfaces.IWork;

public class Employee extends Human implements IWork, IStudy {
    private String position;
    private float salary;

    public Employee(String position, float salary, String name, int age, boolean isStudent){
        super(name, age, isStudent);
        this.position = position;
        this.salary = salary;
    }

    public Employee() {}

    @Override
    public String performDailyTask() {
        return("I work as a manager at a company");
    }

    @Override
    public void sayHello() {
        System.out.println("Good morning, I'm an employee.");
    }

    @Override
    public void work() {
        System.out.println("I am doing my job.");
    }

    @Override
    public void getPaid() {
        System.out.println("I received my salary: " + salary);
    }

    @Override
    public void study() {
        System.out.println("I am taking professional courses.");
    }

    @Override
    public void takeExam() {
        System.out.println("I am passing a qualification test.");
    }


    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public float getSalary() { return salary; }
    public void setSalary (float salary) { this.salary = salary; }



}
