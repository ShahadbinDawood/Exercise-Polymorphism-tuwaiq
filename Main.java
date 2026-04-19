import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Vehicle> rentedVehicle = new ArrayList<>();
        boolean finish =false;
        System.out.println("Vehicle Rental System\n1.Rent a Car\n2.Rent a Bike\n3.Rent a Truck\n4.View Rented Vehicle\n5.Exit ");

        do{
            System.out.print("Enter your choice: ");

            try {
                int num =input.nextInt();
                switch (num) {
                    case 1:
                        String model = null;
                        int days = 0;
                        try {
                            System.out.print("Car Model: ");
                            input.nextLine();
                            model = input.nextLine();
                            System.out.print("Rental Days: ");
                            days = input.nextInt();

                        } catch (Exception e) {
                            throw new RuntimeException("invalid input ");
                        }
                        rentedVehicle.add(new Car(model, days));
                        break;
                    case 2:
                        String brand = null;
                        int hour = 0;
                        try {
                            System.out.print("Bike Brand: ");
                            input.nextLine();
                            brand = input.nextLine();
                            System.out.print("Rental hours: ");
                            hour = input.nextInt();

                        } catch (Exception e) {
                            throw new RuntimeException("invalid input ");
                        }
                        rentedVehicle.add(new Bike(brand, hour));
                        break;
                    case 3:
                        String type = null;
                        int week = 0;
                        try {
                            System.out.print("Truck Type: ");
                            input.nextLine();
                            type = input.nextLine();
                            System.out.print("Rental weeks: ");
                            week = input.nextInt();
                        } catch (Exception e) {
                            throw new RuntimeException("invalid input ");
                        }
                        rentedVehicle.add(new Truck(type, week));
                        break;
                    case 4:
                        System.out.println("Rented Vehicle : ");
                        for (Vehicle v : rentedVehicle) {
                            v.displayDetails();
                        }
                        break;
                    case 5:
                        System.out.println("Thank you for using the Vehicle Rental System!");
                        finish = true;
                        break;
                    default:
                        System.out.println("Enter a valid input !!  ");

                }
            } catch (RuntimeException e) {
                System.out.println("Enter a valid input !");
                break;
            }

        }while (!finish);
    }

}