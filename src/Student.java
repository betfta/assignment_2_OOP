public class Student extends Human{
    private String major;
    private int gpa;

    public Student (String major, int gpa, String name, int age, boolean isStudent) {
        super(name, age, isStudent);
        this.major = major;
        this.gpa = gpa;
    }

    public Student(String mediaTechnologies, double v, String name) {
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public int getGpa() { return gpa; }
    public void setGpa(int gpa) { this.gpa = gpa; }

    @Override
    public String performDailyTask() {
        return "I study at a university";
    }

}
