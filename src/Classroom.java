public class Classroom extends Facility {

    private boolean smartBoard;

    public Classroom(int facilityId,
                     String facilityName,
                     int capacity,
                     String location,
                     boolean smartBoard) {

        super(facilityId, facilityName, capacity, location);

        this.smartBoard = smartBoard;
    }

    public boolean hasSmartBoard() {
        return smartBoard;
    }

    @Override
    public String getFacilityType() {
        return "Classroom";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Classroom Details ---");

        displayCommonDetails();

        System.out.println("Smart Board: " + smartBoard);
    }

    @Override
    public double calculateBookingFee(int hours) {

        return CLASSROOM_RATE * hours;
    }
}