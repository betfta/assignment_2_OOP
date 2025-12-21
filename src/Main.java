import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Human human = new Human("Rick", 37, false);
        Employee employee = new Employee("pizza delivery guy", 45.5F, "Glenn", 25, false);
        Student student = new Student("Media technologies", (int) 2.0, "Norman", 20, true);

        System.out.println(human.getName());
        System.out.println(human.getAge());
        System.out.println(human.getIsStudent());

        human.sayHello();

        System.out.println(employee.getPosition());
        System.out.println(employee.getSalary());
        System.out.println(employee.getName());
        System.out.println(employee.getAge());
        System.out.println(employee.getIsStudent());

        System.out.println(employee.performDailyTask());

        System.out.println(student.getMajor());
        System.out.println(student.getGpa());
        System.out.println(student.getName());
        System.out.println(student.getAge());
        System.out.println(student.getIsStudent());

        System.out.println(student.performDailyTask());

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String vName = scanner.nextLine();
        System.out.println("Enter yuur age: ");
        int vAge = Integer.parseInt(scanner.nextLine());
        System.out.println("Are you student?: ");
        String vIsStudent = scanner.nextLine();
    }
}