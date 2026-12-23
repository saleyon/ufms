public class Lecturer extends User {

    private String staffId;
    private String specialization;

    public Lecturer(int userId,
                    String name,
                    String email,
                    String department,
                    String staffId,
                    String specialization) {

        super(userId, name, email, department);

        this.staffId = staffId;
        this.specialization = specialization;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String getUserType() {
        return "Lecturer";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Lecturer Details ---");

        displayCommonDetails();

        System.out.println("Staff ID: " + staffId);

        System.out.println(
            "Specialization: " + specialization
        );
    }
}