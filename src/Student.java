public class Student extends User {

    private String studentId;
    private int yearOfStudy;

    public Student(int userId,
                   String name,
                   String email,
                   String department,
                   String studentId,
                   int yearOfStudy) {

        super(userId, name, email, department);

        this.studentId = studentId;
        this.yearOfStudy = yearOfStudy;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    @Override
    public String getUserType() {
        return "Student";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Student Details ---");

        displayCommonDetails();

        System.out.println("Student ID: " + studentId);
        System.out.println("Year of Study: " + yearOfStudy);
    }
}