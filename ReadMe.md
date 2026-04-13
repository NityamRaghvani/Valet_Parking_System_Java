# **Valet Parking System**

## **📋 Overview**

This is a beginner-friendly Java project that applies core Object-Oriented Programming (OOP) concepts to a real-world valet parking scenario. It features a menu-driven interface to manage vehicle entry, search, and removal with custom error handling.

## **🛠️ Technical Structural Mapping**

According to the project documentation, the following OOP principles are implemented:

* **Interfaces:** Displayable and Parkable define method contracts for behavior abstraction.

* **Inheritance:** The Car class extends the Vehicle abstract blueprint.

* **Polymorphism (Overloading):** Achieved via two versions of parkCar() (one with 4 parameters and one with 2).

* **Encapsulation:** Access modifiers (private, protected) are used throughout all files to control data mutation.

* **Exception Handling:** Manages system limits using ParkingFullException and InvalidValetException within try-catch blocks.

* **Object Composition:** The ValetTicket class "has-a" Car object as a property.

## **📂 Package Layout**

All components are organized within the valetparking package:

* VehicleBase.java: Interfaces, Abstract Class, and Custom Exceptions.

* CarModels.java: Car and ValetTicket class implementations.

* ParkingLot.java: Core parking operations and method overloading logic.

* Main.java: System entry point and interactive menu.

## **💻 Execution Guide**

1. **Extract** the files into a folder named ValetParking.

2. **Open CMD** in that directory.

3. **Compile:** javac \-d . "valetparking\\\*.java"

4. **Run:** java valetparking.Main  
