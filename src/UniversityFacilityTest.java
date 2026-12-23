import java.util.Scanner;

public class UniversityFacilityTest {

    private static final Scanner scanner = new Scanner(System.in);

    private static final FacilityService service =
            new FacilityService();

    public static void main(String[] args) {

        // Load sample data
        initializeData();

        int choice;

        do {

            displayMenu();

            try {

                choice = readInt("Enter your choice: ");

                switch (choice) {

                    case 1:
                        addFacility();
                        break;

                    case 2:
                        addUser();
                        break;

                    case 3:
                        reserveFacility();
                        break;

                    case 4:
                        cancelReservation();
                        break;

                    case 5:
                        service.displayAllFacilities();
                        break;

                    case 6:
                        service.displayAvailableFacilities();
                        break;

                    case 7:
                        service.displayAllUsers();
                        break;

                    case 8:
                        service.displayAllReservations();
                        break;

                    case 9:
                        generateBill();
                        break;

                    case 10:
                        searchFacility();
                        break;

                    case 11:
                        removeFacility();
                        break;

                    case 0:
                        System.out.println(
                            "Exiting University Facility System."
                        );
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }

            } catch (FacilityNotFoundException |
                     FacilityUnavailableException |
                     InvalidBookingException e) {

                System.out.println(
                    "Error: " + e.getMessage()
                );

                choice = -1;

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid input. Please enter an integer."
                );

                choice = -1;
            }

        } while (choice != 0);

        scanner.close();
    }

    // =====================================
    // MAIN MENU
    // =====================================

    public static void displayMenu() {

        System.out.println(
            "\n=========================================="
        );

        System.out.println(
            " UNIVERSITY FACILITY MANAGEMENT SYSTEM"
        );

        System.out.println(
            "=========================================="
        );

        System.out.println("1.  Add Facility");
        System.out.println("2.  Add User");
        System.out.println("3.  Reserve Facility");
        System.out.println("4.  Cancel Reservation");
        System.out.println("5.  Display All Facilities");
        System.out.println("6.  Display Available Facilities");
        System.out.println("7.  Display All Users");
        System.out.println("8.  Display All Reservations");
        System.out.println("9.  Generate Booking Bill");
        System.out.println("10. Search Facility");
        System.out.println("11. Remove Facility");
        System.out.println("0.  Exit");

        System.out.println(
            "=========================================="
        );
    }

    // =====================================
    // INPUT METHODS
    // =====================================

    public static int readInt(String message) {

        System.out.print(message);

        return Integer.parseInt(scanner.nextLine());
    }

    public static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    public static boolean readBoolean(String message) {

        while (true) {

            String answer = readString(message);

            if (answer.equalsIgnoreCase("yes") ||
                answer.equalsIgnoreCase("y")) {

                return true;
            }

            if (answer.equalsIgnoreCase("no") ||
                answer.equalsIgnoreCase("n")) {

                return false;
            }

            System.out.println("Enter yes or no.");
        }
    }

    // =====================================
    // ADD FACILITY
    // =====================================

    public static void addFacility()
            throws InvalidBookingException {

        System.out.println("\n--- Add Facility ---");

        System.out.println("1. Classroom");
        System.out.println("2. Laboratory");
        System.out.println("3. Auditorium");
        System.out.println("4. Meeting Hall");
        System.out.println("5. Library");

        int type = readInt("Select facility type: ");

        if (type < 1 || type > 5) {

            System.out.println("Invalid facility type.");
            return;
        }

        int id = readInt("Enter facility ID: ");

        String name = readString("Enter facility name: ");

        int capacity = readInt("Enter capacity: ");

        String location = readString("Enter location: ");

        Facility facility;

        switch (type) {

            case 1:

                boolean smartBoard =
                    readBoolean("Has smart board? (yes/no): ");

                facility = new Classroom(
                    id, name, capacity, location, smartBoard
                );

                break;

            case 2:

                String labType =
                    readString("Enter laboratory type: ");

                int computers =
                    readInt("Number of computers: ");

                facility = new Laboratory(
                    id, name, capacity, location,
                    labType, computers
                );

                break;

            case 3:

                boolean soundSystem =
                    readBoolean("Has sound system? (yes/no): ");

                facility = new Auditorium(
                    id, name, capacity, location, soundSystem
                );

                break;

            case 4:

                boolean projector =
                    readBoolean("Has projector? (yes/no): ");

                facility = new MeetingHall(
                    id, name, capacity, location, projector
                );

                break;

            case 5:

                int books =
                    readInt("Number of books: ");

                facility = new Library(
                    id, name, capacity, location, books
                );

                break;

            default:
                return;
        }

        // Polymorphism
        service.addFacility(facility);
    }

    // =====================================
    // ADD USER
    // =====================================

    public static void addUser()
            throws InvalidBookingException {

        System.out.println("\n--- Add User ---");

        System.out.println("1. Student");
        System.out.println("2. Lecturer");

        int type = readInt("Select user type: ");

        if (type != 1 && type != 2) {

            System.out.println("Invalid user type.");
            return;
        }

        int id = readInt("Enter user ID: ");

        String name = readString("Enter name: ");

        String email = readString("Enter email: ");

        String department = readString("Enter department: ");

        User user;

        if (type == 1) {

            String studentId =
                readString("Enter student ID: ");

            int year =
                readInt("Enter year of study: ");

            user = new Student(
                id, name, email, department, studentId, year
            );

        } else {

            String staffId =
                readString("Enter staff ID: ");

            String specialization =
                readString("Enter specialization: ");

            user = new Lecturer(
                id, name, email, department,
                staffId, specialization
            );
        }

        service.addUser(user);
    }

    // =====================================
    // RESERVE FACILITY
    // =====================================

    public static void reserveFacility()
            throws FacilityNotFoundException,
                   FacilityUnavailableException,
                   InvalidBookingException {

        service.displayAvailableFacilities();

        int facilityId = readInt("Enter facility ID: ");

        int userId = readInt("Enter user ID: ");

        int hours = readInt("Enter booking duration in hours: ");

        service.reserveFacility(facilityId, userId, hours);
    }

    // =====================================
    // CANCEL RESERVATION
    // =====================================

    public static void cancelReservation()
            throws InvalidBookingException {

        int id = readInt("Enter reservation ID: ");

        service.cancelReservation(id);
    }

    // =====================================
    // GENERATE BILL
    // =====================================

    public static void generateBill()
            throws InvalidBookingException {

        int id = readInt("Enter reservation ID: ");

        service.generateBill(id);
    }

    // =====================================
    // SEARCH FACILITY
    // =====================================

    public static void searchFacility()
            throws FacilityNotFoundException {

        int id = readInt("Enter facility ID: ");

        Facility facility = service.findFacility(id);

        facility.displayDetails();
    }

    // =====================================
    // REMOVE FACILITY
    // =====================================

    public static void removeFacility()
            throws FacilityNotFoundException,
                   InvalidBookingException {

        int id = readInt("Enter facility ID: ");

        service.removeFacility(id);
    }

    // =====================================
    // INITIALIZE SAMPLE DATA
    // =====================================

    public static void initializeData() {

        try {

            // Register facilities

            service.addFacility(
                new Classroom(
                    101,
                    "Classroom A101",
                    60,
                    "Engineering Building",
                    true
                )
            );

            service.addFacility(
                new Laboratory(
                    102,
                    "Computer Science Lab",
                    40,
                    "ICT Building",
                    "Computer Science",
                    40
                )
            );

            service.addFacility(
                new Auditorium(
                    103,
                    "Main Auditorium",
                    500,
                    "Main Campus",
                    true
                )
            );

            service.addFacility(
                new MeetingHall(
                    104,
                    "Conference Hall",
                    100,
                    "Administration Building",
                    true
                )
            );

            service.addFacility(
                new Library(
                    105,
                    "Digital Library",
                    200,
                    "Central Campus",
                    5000
                )
            );

            // Register students

            service.addUser(
                new Student(
                    1,
                    "Abebe",
                    "abebe@university.edu",
                    "Computer Science",
                    "CS001",
                    2
                )
            );

            service.addUser(
                new Student(
                    2,
                    "Sara",
                    "sara@university.edu",
                    "Electrical Engineering",
                    "EE002",
                    3
                )
            );

            // Register lecturer

            service.addUser(
                new Lecturer(
                    3,
                    "Daniel",
                    "daniel@university.edu",
                    "Computer Science",
                    "STF003",
                    "Artificial Intelligence"
                )
            );

        } catch (InvalidBookingException e) {

            System.out.println(
                "Initialization error: " + e.getMessage()
            );
        }
    }
}