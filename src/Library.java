public class Library extends Facility {

    private int numberOfBooks;

    public Library(int facilityId,
                   String facilityName,
                   int capacity,
                   String location,
                   int numberOfBooks) {

        super(facilityId, facilityName, capacity, location);

        this.numberOfBooks = numberOfBooks;
    }

    public int getNumberOfBooks() {
        return numberOfBooks;
    }

    @Override
    public String getFacilityType() {
        return "Library";
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Library Details ---");

        displayCommonDetails();

        System.out.println("Number of Books: " + numberOfBooks);
    }

    @Override
    public double calculateBookingFee(int hours) {

        return LIBRARY_RATE * hours;
    }
}