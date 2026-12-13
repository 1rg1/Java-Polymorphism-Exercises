//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
List<Vehicle> rentedVehicles = new ArrayList<>();

    System.out.println("Vehicle Rental System\n");

    System.out.println("1.Rent a Car\n2.Rent a Bike\n" +
            "3.Rent a Truck\n4.View Rented Vehicles\n5.Exit");

    int choice = 0;
do {
    System.out.println("\nEnter your choice:");
    choice= sc.nextInt();
    sc.nextLine();

    if(choice>5 || choice<1){
        System.out.println("Invalid Choice! ");
        continue;
    }
    else if (choice == 1) {
        System.out.println("Enter car model: ");
        String model = sc.nextLine();
        System.out.println("Enter rental days: ");
        int days= sc.nextInt();
        sc.nextLine();

        Vehicle car1 = new Car (model, days);
        car1.displayDetails();
        rentedVehicles.add(car1);
    }
    else if (choice == 2) {
        System.out.println("Enter bike brand: ");
        String brand = sc.nextLine();
        System.out.println("Enter rental hours: ");
        int hours= sc.nextInt();
        sc.nextLine();

        Vehicle bike1 = new Bike(brand, hours);
        bike1.displayDetails();
        rentedVehicles.add(bike1);

    }
    else if (choice == 3) {
        System.out.println("Enter truck type: ");
        String type = sc.nextLine();
        System.out.println("Enter rental weeks: ");
        int weeks = sc.nextInt();
        sc.nextLine();

        Vehicle truck1 = new Truck(type, weeks);
        truck1.displayDetails();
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
