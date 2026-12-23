public abstract class Facility implements BookingRules {

    // Encapsulated attributes
    private int facilityId;
    private String facilityName;
    private int capacity;
    private String location;
    private boolean available;

    // Constructor
    public Facility(int facilityId,
                    String facilityName,
                    int capacity,
                    String location) {

        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.capacity = capacity;
        this.location = location;
        this.available = true;
    }

    // Getters
    public int getFacilityId() {
        return facilityId;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLocation() {
        return location;
    }

    public boolean checkAvailability() {
        return available;
    }

    // Setter
    public void setLocation(String location) {
        this.location = location;
    }

    // Abstract methods
    public abstract void displayDetails();

    public abstract String getFacilityType();

    // Concrete methods
    public void bookFacility()
            throws FacilityUnavailableException {

        if (!available) {
            throw new FacilityUnavailableException(
                "Facility is already booked."
            );
        }

        available = false;
    }

    public void releaseFacility() {
        available = true;
    }

    // Common information display method
    protected void displayCommonDetails() {

        System.out.println("Facility ID: " + facilityId);
        System.out.println("Facility Name: " + facilityName);
        System.out.println("Facility Type: " + getFacilityType());
        System.out.println("Capacity: " + capacity);
        System.out.println("Location: " + location);
        System.out.println("Available: " + available);
    }

    // Common billing implementation
    @Override
    public void printBookingBill(int hours) {

        double baseFee = calculateBookingFee(hours);

        double serviceCharge =
                baseFee * SERVICE_CHARGE_PERCENTAGE;

        double total = baseFee + serviceCharge;

        System.out.println("\n----- BOOKING BILL -----");
        System.out.println("Facility: " + facilityName);
        System.out.println("Duration: " + hours + " hours");

        System.out.printf("Base Fee: %.2f ETB%n", baseFee);

        System.out.printf(
            "Service Charge: %.2f ETB%n",
            serviceCharge
        );

        System.out.printf("Total: %.2f ETB%n", total);
    }
}