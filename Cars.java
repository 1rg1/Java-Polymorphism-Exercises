public class Cars implements Vehicle {
    private String model;
    private int days;
    final static int dailyRate =50;
    //constructor

    public Cars() {
    }

    public Cars(String model , int days) {
        this.model = model;
        this.days = days;
    }


    @Override
    public double calculateRentalCost() {
        return dailyRate*days;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nCar Model Is: "+this.model
                +"\nDaily Rental Rate " + dailyRate + " $ days\nRental Cost Is: "+this.calculateRentalCost());
    }

}
