package main;

import models.*;
import interfaces.*;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Media technologies", 3.2f, "Norman", 20, true, "AITU");

        Human student2 = new Student("Art", 4.0f, "Rick", 37, true, "Astana IT");

        IStudy student3 = new Student("History", 2.6f, "Shane", 22, true, "KazNU");

        Employee employee1 = new Employee("Pizza delivery guy", 45.5F, "Glenn", 25, false);
        Human employee2 = new Employee("Manager", 100.0F, "Maggie", 24, false);
        IWork employee3 = new Employee("Developer", 200.0F, "Daryl", 30, false);
        IStudy employee4 = new Employee("Intern", 20.0F, "Beth", 19, false);

        System.out.println("========= STUDENT SECTION =========");
        System.out.println("--- Student 1 ---");
        student1.sayHello();
        student1.study();
        student1.takeExam();
        student1.showIdCard();
        System.out.println(student1.performDailyTask());

        System.out.println("--- Student 2 ---");
        student2.sayHello();
        System.out.println(student2.performDailyTask());


        System.out.println("--- Student 3 ---");
        student3.study();
        student3.takeExam();

        System.out.println("Major: " + student1.getMajor());

        System.out.println("========= EMPLOYEE SECTION =========");
        System.out.println("--- Employee 1 ---");
        employee1.sayHello();
        employee1.work();
        employee1.getPaid();
        employee1.study();
        System.out.println(employee1.performDailyTask());

        System.out.println("--- Employee 2 ---");
        employee2.sayHello();
        System.out.println(employee2.performDailyTask());

        System.out.println("--- Employee 3 ---");
        employee3.work();
        employee3.getPaid();

        System.out.println("--- Employee 4 ---");
        employee4.study();
        employee4.takeExam();
    }
}