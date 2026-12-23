public class Laboratory extends Facility {

    private String labType;
    private int numberOfComputers;

    public Laboratory(int facilityId,
                      String facilityName,
                      int capacity,
                      String location,
                      String labType,
                      int numberOfComputers) {

        super(facilityId, facilityName, capacity, location);

        this.labType = labType;
        this.numberOfComputers = numberOfComputers;
    }

    public String getLabType() {
        return labType;
    }

    public int getNumberOfComputers() {
        return numberOfComputers;
    }

    @Override
    public String getFacilityType() {
        return "Laboratory";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Laboratory Details ---");

        displayCommonDetails();

        System.out.println("Laboratory Type: " + labType);

        System.out.println(
            "Number of Computers: " + numberOfComputers
        );
    }

    @Override
    public double calculateBookingFee(int hours) {

        return LABORATORY_RATE * hours;
    }
}