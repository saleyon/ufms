public class MeetingHall extends Facility {

    private boolean projector;

    public MeetingHall(int facilityId,
                       String facilityName,
                       int capacity,
                       String location,
                       boolean projector) {

        super(facilityId, facilityName, capacity, location);

        this.projector = projector;
    }

    public boolean hasProjector() {
        return projector;
    }

    @Override
    public String getFacilityType() {
        return "Meeting Hall";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Meeting Hall Details ---");

        displayCommonDetails();

        System.out.println("Projector: " + projector);
    }

    @Override
    public double calculateBookingFee(int hours) {

        return MEETING_HALL_RATE * hours;
    }
}