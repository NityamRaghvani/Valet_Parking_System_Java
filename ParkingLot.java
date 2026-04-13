// Contains: Implements Parkable, Method Overloading, Exception Handling
package valetparking;

import java.util.ArrayList;
// Implementation of the Parkable interface
class ParkingLot implements Parkable {
    // Member Variables: Storage for tickets and system constraints
    private ArrayList<ValetTicket> tickets = new ArrayList<>();
    private int maxCapacity;
    private int nextValetNo = 1;
    // CONSTRUCTOR: Sets the maximum allowed cars for this instance
    ParkingLot(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    // METHOD OVERLOADING
    // Version 1: Park with ALL details
    @Override
    public void parkCar(String carNo, String owner, String date, String time)
            throws ParkingFullException, InvalidValetException {

        // EXCEPTION HANDLING - validate input
        if (carNo == null || carNo.trim().isEmpty()) {
            throw new InvalidValetException("Car number cannot be empty!");
        }
        if (tickets.size() >= maxCapacity) {
            throw new ParkingFullException("Parking is FULL! Max capacity: " + maxCapacity);
        }
        // Object Instantiation and Logic: Creating ticket and updating list
        Car car = new Car(carNo, owner);
        ValetTicket ticket = new ValetTicket(car, nextValetNo++, date, time);
        tickets.add(ticket);

        System.out.println("\n>>> Car parked successfully!");
        ticket.printTicket();
    }
    
    // Version 2: Park with DEFAULT date & time (OVERLOADED)
    @Override
    public void parkCar(String carNo, String owner)
            throws ParkingFullException, InvalidValetException {

        parkCar(carNo, owner, "11-04-2026", "10:00 AM");
        System.out.println("  (Default date & time used)");
    }
    // Display Logic: Iterating through the list to show all active records
    @Override
    public void showAllCars() {
        if (tickets.isEmpty()) {
            System.out.println("\nNo cars parked yet.");
            return;
        }
        System.out.println("\n========== ALL PARKED CARS ==========");
        for (ValetTicket t : tickets) {
            t.printTicket();
        }
        System.out.println("Total cars: " + tickets.size() + "/" + maxCapacity);
    }
    // Search Logic: Comparing string input against car records
    @Override
    public void searchCar(String carNo) {
        for (ValetTicket t : tickets) {
            if (t.getCar().carNo.equalsIgnoreCase(carNo)) {
                System.out.println("\n>>> Car Found!");
                t.printTicket();
                return;
            }
        }
        System.out.println("\n>>> Car '" + carNo + "' not found.");
    }
    // Removal Logic: Finding and deleting an object by its index
    @Override
    public void removeCar(String carNo) {
        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getCar().carNo.equalsIgnoreCase(carNo)) {
                System.out.println("\n>>> Car removed from parking:");
                tickets.get(i).printTicket();
                tickets.remove(i);
                return;
            }
        }
        System.out.println("\n>>> Car not found.");
    }
}
