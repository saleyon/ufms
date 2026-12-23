public class Reservation {

    private int reservationId;
    private User user;
    private Facility facility;
    private int hours;
    private double totalFee;

    public Reservation(int reservationId,
                       User user,
                       Facility facility,
                       int hours) {

        this.reservationId = reservationId;
        this.user = user;
        this.facility = facility;
        this.hours = hours;

        double baseFee = facility.calculateBookingFee(hours);

        this.totalFee = baseFee +
            (baseFee * BookingRules.SERVICE_CHARGE_PERCENTAGE);
    }

    // Getters
    public int getReservationId() {
        return reservationId;
    }

    public User getUser() {
        return user;
    }

    public Facility getFacility() {
        return facility;
    }

    public int getHours() {
        return hours;
    }

    public double getTotalFee() {
        return totalFee;
    }

    // Display reservation information
    public void displayReservation() {

        System.out.println("\n--- Reservation Details ---");

        System.out.println(
            "Reservation ID: " + reservationId
        );

        System.out.println("User: " + user.getName());

        System.out.println(
            "User Type: " + user.getUserType()
        );

        System.out.println(
            "Facility: " + facility.getFacilityName()
        );

        System.out.println(
            "Facility Type: " + facility.getFacilityType()
        );

        System.out.println("Duration: " + hours + " hours");

        System.out.printf("Total Fee: %.2f ETB%n", totalFee);
    }

    // Generate booking bill
    public void generateBill() {

        System.out.println("Reservation ID: " + reservationId);

        System.out.println("Booked By: " + user.getName());

        facility.printBookingBill(hours);
    }
}