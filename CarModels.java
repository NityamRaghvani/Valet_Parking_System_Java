// Contains: Car (Inheritance) + ValetTicket (Constructor)
package valetparking;

// INHERITANCE
class Car extends Vehicle implements Displayable {
    private String ownerName;

    //CONSTRUCTOR- calls using super()
    Car(String carNo, String ownerName) {
        super(carNo);  
        this.ownerName = ownerName;
    }
    // overriding the abstract method from the Vehicle class
    @Override
    String getType() {
        return "Car";
    }
    // implementing the method from the Displayable interface
    @Override
    public void displayInfo() {
        System.out.println("  Type      : " + getType());
        System.out.println("  Car No    : " + carNo);
        System.out.println("  Owner     : " + ownerName);
    }
}
// COMPOSITION: This class stores a Car object as one of its attributes
class ValetTicket {
    private Car car;
    private int valetNo;
    private String date;
    private String time;
    // CONSTRUCTOR: Initializes the ticket with car details, ticket number, and timestamps
    ValetTicket(Car car, int valetNo, String date, String time) {
        this.car = car;
        this.valetNo = valetNo;
        this.date = date;
        this.time = time;
    }
    // Method to format and print the final ticket output
    void printTicket() {
        System.out.println("---------- VALET TICKET ----------");
        System.out.println("  Valet No  : " + valetNo);
        car.displayInfo();  // Using interface method
        System.out.println("  Date      : " + date);
        System.out.println("  Time      : " + time);
        System.out.println("----------------------------------");
    }
    // Getter Method: Returns the Car object associated with this ticket
    Car getCar() {
        return car;
    }
}
