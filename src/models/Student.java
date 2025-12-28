package models;

import interfaces.IStudy;

public final class Student extends Human implements IStudy {
    private String major;
    private float gpa;
    private final String university;

    public Student (String major, float gpa, String name, int age, boolean isStudent, String university) {
        super(name, age, isStudent);
        this.major = major;
        this.gpa = gpa;
        this.university = university;

    }

    @Override
    public String performDailyTask() {
        return "I study at a university" + university;
    }

    @Override
    public void study() {
        System.out.println("I am studying " + major);
    }

    @Override
    public void takeExam() {
        System.out.println("I am taking an exam now");
    }

    public final void showIdCard() {
        System.out.println("Student ID card shown");
    }


    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }


}
