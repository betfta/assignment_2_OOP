public class Employee extends Human{
    private String position;
    private float salary;

    public Employee(String position, float salary, String name, int age, boolean isStudent){
        super(name, age, isStudent);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public float getSalary() { return salary; }
    public void setSalary (float salary) { this.salary = salary; }

    @Override
    public String performDailyTask() {
        return "I work as a manager at a company";
    }


}
