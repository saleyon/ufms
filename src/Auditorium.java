public class Auditorium extends Facility {

    private boolean soundSystem;

    public Auditorium(int facilityId,
                      String facilityName,
                      int capacity,
                      String location,
                      boolean soundSystem) {

        super(facilityId, facilityName, capacity, location);

        this.soundSystem = soundSystem;
    }

    public boolean hasSoundSystem() {
        return soundSystem;
    }

    @Override
    public String getFacilityType() {
        return "Auditorium";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Auditorium Details ---");

        displayCommonDetails();

        System.out.println("Sound System: " + soundSystem);
    }

    @Override
    public double calculateBookingFee(int hours) {

        return AUDITORIUM_RATE * hours;
    }
}