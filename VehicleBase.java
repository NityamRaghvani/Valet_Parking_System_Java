// Contains: Interface, Abstract Class, Custom Exceptions
package valetparking;
// Interface for display behaviors
interface Displayable {
    void displayInfo();
}
// Interface for parking operations
interface Parkable {
    void parkCar(String carNo, String owner, String date, String time) throws ParkingFullException, InvalidValetException;
    void parkCar(String carNo, String owner) throws ParkingFullException, InvalidValetException;
    void showAllCars();
    void searchCar(String carNo);
    void removeCar(String carNo);
}
// Abstract base class for vehicle blueprint
abstract class Vehicle {
    protected String carNo;

    // CONSTRUCTOR
    Vehicle(String carNo) {
        this.carNo = carNo;
    }
    // Abstract method: To be implemented by specific vehicle types
    abstract String getType();
    void showCarNo() {
        System.out.println("Car Number: " + carNo);
    }
}

// (Exception Handling)
class ParkingFullException extends Exception {
    // Constructor: Passes error message to parent Exception class
    ParkingFullException(String message) {
        super(message);
    }
}

class InvalidValetException extends Exception {
    // Constructor: Passes error message to parent Exception class
    InvalidValetException(String message) {
        super(message);
    }
}
