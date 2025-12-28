package model;

public final class Student extends Human implements IStudy {

    private String major;
    private float gradePointAverage;

    public final int MAX_GRADE_POINT_AVERAGE = 4;

    public Student(int age, String name, boolean male,
                   String major, float gradePointAverage) {
        super(age, name, male);
        this.major = major;
        this.gradePointAverage = gradePointAverage;
    }

    @Override
    public void study() {
        System.out.println("Student is praying to get good results on finals");
    }

    @Override
    public void takeExam() {
        System.out.println("Exam is about to destroy this poor student");
    }

    public final void showGradePointAverage() {
        System.out.println("GPA: " + gradePointAverage);
    }

    @Override
    public String getType() {
        return "Student";
    }
}