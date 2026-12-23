public abstract class User {

    private int userId;
    private String name;
    private String email;
    private String department;

    // Constructor
    public User(int userId,
                String name,
                String email,
                String department) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    // Concrete method
    public void updateEmail(String email) {
        this.email = email;
    }

    // Abstract methods
    public abstract void displayDetails();

    public abstract String getUserType();

    protected void displayCommonDetails() {

        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("User Type: " + getUserType());
    }
}