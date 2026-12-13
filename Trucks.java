public class Trucks implements Vehicle{
    private String type;
    private int week;
    final static int weeklyRate =500;
    //constructor
    public Trucks() {
    }

    public Trucks(String type ,int week) {
        this.type = type;
        this.week = week;
    }

    @Override
    public double calculateRentalCost() {
        return weeklyRate*week;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nTruck Type Is: "+this.type
        +"\nWeekly Rental Rate  " + weeklyRate + " $\nTotal Rental Cost Is: "+this.calculateRentalCost());
    }
}
