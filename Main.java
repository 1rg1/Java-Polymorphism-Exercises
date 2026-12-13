//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
List<Vehicle> rentedVehicles = new ArrayList<>();

    System.out.println("Vehicle Rental System\n");

    System.out.println("1.Rental a Car\n2.Rental a Bike\n" +
            "3.Rental a Truck\n4.Veiw rented Vehicles\n5.Exit");
    int choice = 0;
    Vehicle car1 ;
    Vehicle bike1;
    Vehicle truck1;
do {
    System.out.println("\nEnter your choice:");
    choice= sc.nextInt();

    if(choice>5 || choice<1){
        System.out.println("Invalid Choice! ");
        continue;
    }
    else if (choice == 1) {
        System.out.println("Enter car model: ");
        String model = sc.next();
        System.out.println("Enter rental days: ");
        int days= sc.nextInt();

        car1 = new Cars(model,days);
        car1.displayDetails();
        rentedVehicles.add(car1);
    }
    else if (choice == 2) {
        System.out.println("Enter bike brand: ");
        String brand = sc.next();
        System.out.println("Enter rental hours: ");
        int hours= sc.nextInt();

        bike1 = new Bikes(brand, hours);
        bike1.displayDetails();
        rentedVehicles.add(bike1);

    }
    else if (choice == 3) {
        System.out.println("Enter truck type: ");
        String type = sc.next();
        System.out.println("Enter rental weeks: ");
        int weeks = sc.nextInt();

        truck1 = new Trucks(type , weeks);
        rentedVehicles.add(truck1);

    }
    else if (choice == 4) {

        if(!rentedVehicles.isEmpty()) {
            int count =1;
            System.out.println(rentedVehicles.size() + " Rented Vehicles:");
            for (Vehicle vehicle : rentedVehicles) {
                System.out.print(count+". ");
                vehicle.displayDetails();
                count++;
            }
        }
        else
            System.out.println("No Rented Vehicles.");
    }

}while(choice!=5);

    System.out.println("Thank you for using the Vehicle Rental System!");

}
