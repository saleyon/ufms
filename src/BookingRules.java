public interface BookingRules {

    // Interface constants
    double CLASSROOM_RATE = 500.0;
    double LABORATORY_RATE = 1000.0;
    double AUDITORIUM_RATE = 3000.0;
    double MEETING_HALL_RATE = 1500.0;
    double LIBRARY_RATE = 300.0;

    double SERVICE_CHARGE_PERCENTAGE = 0.10;

    // Abstract methods
    double calculateBookingFee(int hours);

    void printBookingBill(int hours);
}