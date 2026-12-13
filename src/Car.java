public class Car implements Vehicle {
    private String model;
    private int days;
    private final static double DAILY_RATE =50;
    //constructor
    public Car() {
    }

    public Car(String model , int days) {
        this.model = model;
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE *days;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model Is: "+this.model
                +"\nDaily Rental Rate " + DAILY_RATE + " $ days\nRental Cost Is: "
                +this.calculateRentalCost());
    }

}
