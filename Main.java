// Main file
// Contains: Entry point, Menu, try-catch Exception Handling
package valetparking;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialization: Setup scanner for input and define parking capacity
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(5);  // !Max 5 cars!

        System.out.println("=====================================");
        System.out.println("   WELCOME TO VALET PARKING SYSTEM   ");
        System.out.println("=====================================");
        // Control Variable: Manages the lifecycle of the menu loop
        boolean running = true;
        // Program Loop: Keeps the system active until user selects exit
        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Park a Car (with date & time)");
            System.out.println("2. Park a Car (default date & time)");
            System.out.println("3. View All Parked Cars");
            System.out.println("4. Search a Car");
            System.out.println("5. Remove a Car (Exit Parking)");
            System.out.println("6. Exit System");
            System.out.print("Choose option: ");

            int choice;

            // EXCEPTION HANDLING: Validates that input is a numeric integer
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            // TRY-CATCH BLOCK: Manages custom business logic exceptions
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Car Number : ");
                        String carNo1 = sc.nextLine();
                        System.out.print("Enter Owner Name : ");
                        String owner1 = sc.nextLine();
                        System.out.print("Enter Date (DD-MM-YYYY): ");
                        String date = sc.nextLine();
                        System.out.print("Enter Time (HH:MM AM/PM): ");
                        String time = sc.nextLine();
                        lot.parkCar(carNo1, owner1, date, time);
                        break;

                    case 2:
                        // Overloading: Utilizing the simplified parkCar method
                        System.out.print("Enter Car Number : ");
                        String carNo2 = sc.nextLine();
                        System.out.print("Enter Owner Name : ");
                        String owner2 = sc.nextLine();
                        lot.parkCar(carNo2, owner2);  // OVERLOADED method
                        break;

                    case 3:
                        lot.showAllCars();
                        break;

                    case 4:
                        System.out.print("Enter Car Number to search: ");
                        lot.searchCar(sc.nextLine());
                        break;

                    case 5:
                        System.out.print("Enter Car Number to remove: ");
                        lot.removeCar(sc.nextLine());
                        break;

                    case 6:
                        // Termination: Safely closing the loop
                        running = false;
                        System.out.println("Thank you! Goodbye.");
                        break;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (ParkingFullException e) {
                // Handling specific capacity error from ParkingLot class
                System.out.println("ERROR: " + e.getMessage());
            } catch (InvalidValetException e) {
                // Handling specific validation error from ParkingLot class
                System.out.println("ERROR: " + e.getMessage());
            }
        }

        sc.close();
    }
}
