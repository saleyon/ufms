import java.util.ArrayList;
import java.util.List;

public class FacilityService {

    private List<Facility> facilities;
    private List<User> users;
    private List<Reservation> reservations;

    private int nextReservationId;

    public FacilityService() {

        facilities = new ArrayList<>();
        users = new ArrayList<>();
        reservations = new ArrayList<>();

        nextReservationId = 1;
    }

    // =====================================
    // FACILITY MANAGEMENT
    // =====================================

    // Polymorphism: accepts any Facility subclass
    public void addFacility(Facility facility)
            throws InvalidBookingException {

        if (facility.getFacilityId() <= 0 ||
            facility.getCapacity() <= 0) {

            throw new InvalidBookingException(
                "Facility ID and capacity must be positive."
            );
        }

        for (Facility f : facilities) {

            if (f.getFacilityId() == facility.getFacilityId()) {

                throw new InvalidBookingException(
                    "Facility ID already exists."
                );
            }
        }

        facilities.add(facility);

        System.out.println("Facility added successfully.");
    }

    // Search facility by ID
    public Facility findFacility(int facilityId)
            throws FacilityNotFoundException {

        for (Facility facility : facilities) {

            if (facility.getFacilityId() == facilityId) {
                return facility;
            }
        }

        throw new FacilityNotFoundException(
            "Facility with ID " + facilityId + " not found."
        );
    }

    // Display all facilities
    public void displayAllFacilities() {

        if (facilities.isEmpty()) {

            System.out.println("No facilities registered.");
            return;
        }

        System.out.println("\n===== ALL FACILITIES =====");

        for (Facility facility : facilities) {

            // Runtime polymorphism
            facility.displayDetails();
        }
    }

    // Display available facilities
    public void displayAvailableFacilities() {

        boolean found = false;

        System.out.println("\n===== AVAILABLE FACILITIES =====");

        for (Facility facility : facilities) {

            if (facility.checkAvailability()) {

                facility.displayDetails();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No available facilities.");
        }
    }

    // Remove facility
    public void removeFacility(int facilityId)
            throws FacilityNotFoundException,
                   InvalidBookingException {

        Facility facility = findFacility(facilityId);

        if (!facility.checkAvailability()) {

            throw new InvalidBookingException(
                "Cannot remove a booked facility."
            );
        }

        facilities.remove(facility);

        System.out.println("Facility removed successfully.");
    }

    // =====================================
    // USER MANAGEMENT
    // =====================================

    // Polymorphism: accepts Student or Lecturer
    public void addUser(User user)
            throws InvalidBookingException {

        if (user.getUserId() <= 0) {

            throw new InvalidBookingException(
                "User ID must be positive."
            );
        }

        for (User u : users) {

            if (u.getUserId() == user.getUserId()) {

                throw new InvalidBookingException(
                    "User ID already exists."
                );
            }
        }

        users.add(user);

        System.out.println("User added successfully.");
    }

    // Search user
    public User findUser(int userId)
            throws InvalidBookingException {

        for (User user : users) {

            if (user.getUserId() == userId) {
                return user;
            }
        }

        throw new InvalidBookingException(
            "User with ID " + userId + " not found."
        );
    }

    // Display all users
    public void displayAllUsers() {

        if (users.isEmpty()) {

            System.out.println("No users registered.");
            return;
        }

        System.out.println("\n===== ALL USERS =====");

        for (User user : users) {

            // Runtime polymorphism
            user.displayDetails();
        }
    }

    // =====================================
    // RESERVATION MANAGEMENT
    // =====================================

    public void reserveFacility(int facilityId,
                                int userId,
                                int hours)
            throws FacilityNotFoundException,
                   FacilityUnavailableException,
                   InvalidBookingException {

        if (hours <= 0) {

            throw new InvalidBookingException(
                "Booking duration must be greater than zero."
            );
        }

        Facility facility = findFacility(facilityId);

        User user = findUser(userId);

        if (!facility.checkAvailability()) {

            throw new FacilityUnavailableException(
                "Facility is already booked."
            );
        }

        Reservation reservation = new Reservation(
            nextReservationId,
            user,
            facility,
            hours
        );

        facility.bookFacility();

        reservations.add(reservation);

        nextReservationId++;

        System.out.println("Reservation successful.");

        System.out.println(
            "Reservation ID: " +
            reservation.getReservationId()
        );
    }

    // Find reservation
    public Reservation findReservation(int reservationId)
            throws InvalidBookingException {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId()
                    == reservationId) {

                return reservation;
            }
        }

        throw new InvalidBookingException(
            "Reservation not found."
        );
    }

    // Display reservations
    public void displayAllReservations() {

        if (reservations.isEmpty()) {

            System.out.println("No active reservations.");
            return;
        }

        System.out.println("\n===== ACTIVE RESERVATIONS =====");

        for (Reservation reservation : reservations) {

            reservation.displayReservation();
        }
    }

    // Cancel reservation
    public void cancelReservation(int reservationId)
            throws InvalidBookingException {

        Reservation reservation =
                findReservation(reservationId);

        Facility facility = reservation.getFacility();

        facility.releaseFacility();

        reservations.remove(reservation);

        System.out.println("Reservation cancelled successfully.");
    }

    // =====================================
    // BILLING MANAGEMENT
    // =====================================

    public void generateBill(int reservationId)
            throws InvalidBookingException {

        Reservation reservation =
                findReservation(reservationId);

        reservation.generateBill();
    }

    // =====================================
    // SEARCH FACILITY BY TYPE
    // =====================================

    public void searchFacilityByType(String type) {

        boolean found = false;

        for (Facility facility : facilities) {

            if (facility.getFacilityType()
                    .equalsIgnoreCase(type)) {

                facility.displayDetails();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No matching facility found.");
        }
    }
}