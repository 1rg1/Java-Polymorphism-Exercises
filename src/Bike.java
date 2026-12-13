public class Bike implements Vehicle{
    private String brand;
    private int hour;
    private final static double HOUR_RATE =10;
    //constructor
    public Bike() {
    }

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        return HOUR_RATE *hour;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand Is: "+this.brand
                +"\nHourly Rental Rate  " + HOUR_RATE + " $\nTotal Rental Cost is: "
                +this.calculateRentalCost());    }
}
