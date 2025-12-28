import model.*;

public class Main {
    public static void main(String[] args) {

        Human humanStudent = new Student(18, "Miras", true, "Media", 3.8f);
        Human humanEmployee = new Employee(30, "Lebrooon", true, "NBA player", 500000);

        Student student = new Student(19, "Giannis", true, "Computer Science", 3.5f);
        Employee employee = new Employee(40, "Patrick", true, "biznes", 700000);

        IStudy studyReference = new Student(20, "Anna", false, "Math science", 3.9f);
        IWork workReference = new Employee(35, "Mark", true, "energetic engineer", 450000);

        humanStudent.introduce();
        System.out.println(humanStudent.getType());

        humanEmployee.introduce();
        System.out.println(humanEmployee.getType());

        student.study();
        student.takeExam();
        student.showGradePointAverage();

        employee.work();
        employee.getPaid();
        employee.study();

        studyReference.study();
        workReference.work();

        System.out.println("Employees count: " + Employee.employeeCount);
    }
}