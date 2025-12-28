package model;

public class Employee extends Human implements IStudy, IWork {

    private String jobTitle;
    private float salary;

    public static int employeeCount = 0;

    public Employee(int age, String name, boolean male,
                    String jobTitle, float salary) {
        super(age, name, male);
        this.jobTitle = jobTitle;
        this.salary = salary;
        employeeCount++;
    }

    @Override
    public void study() {
        System.out.println("Employee is studying");
    }

    @Override
    public void takeExam() {
        System.out.println("Employee takes a certification exam");
    }

    @Override
    public void work() {
        System.out.println("Employee finaly got job,god blessed");
    }

    @Override
    public void getPaid() {
        System.out.println("Salary: " + salary);
    }

    @Override
    public String getType() {
        return "Employee";
    }
}