public class Truck implements Vehicle{
    private String type;
    private int week;
    private final static double WEEKLY_RATE =500;
    //constructor
    public Truck() {
    }

    public Truck(String type , int week) {
        this.type = type;
        this.week = week;
    }

    @Override
    public double calculateRentalCost() {
        return WEEKLY_RATE *week;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Type Is: "+this.type
        +"\nWeekly Rental Rate  " + WEEKLY_RATE + " $\nTotal Rental Cost Is: "
                +this.calculateRentalCost());
    }
}
