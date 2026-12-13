public class Bikes implements Vehicle{
    private String brand;
    private int hour;
    final static int hourRate =10;

    //constructor
    public Bikes() {
    }

    public Bikes(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }


    @Override
    public double calculateRentalCost() {
        return hourRate*hour;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nBike Brand Is: "+this.brand
                +"\nHourly Rental Rate  " + hourRate + " $\nTotal Rental Cost is: "+this.calculateRentalCost());    }
}
