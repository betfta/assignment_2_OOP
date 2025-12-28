package models;

public abstract class Human {
    protected String name;
    protected int age;
    protected boolean isStudent;

    public Human(String name, int age, boolean isStudent){
        this.name = name;
        this.age = age;
        this.isStudent = isStudent;
    }

    public Human() {}

    public void sayHello() {
        System.out.println("Hello");
    }



    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public boolean getIsStudent() {return isStudent; }
    public void setIsStudent(boolean isStudent) { this.isStudent = isStudent; }


    public abstract String performDailyTask();


}
