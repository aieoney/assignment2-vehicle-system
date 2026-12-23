# Report Vehicle Management System

## A. Project Overview

The purpose of this project: is to manage vehicles and their drivers.

Project includes three types of vehicles: Car, Motorcycle, and Truck.

The project uses inheritance to share common fields and methods between vehicles.
Each Vehicle has a Driver object. The same Driver can be shared by multiple vehicles, which demonstrates aggregation.

## B. Class Hierarchy

-The Vehicle class is an abstract superclass.
Car, Motorcycle, and Truck are subclasses of Vehicle.

-The subclasses override startEngine() and stopEngine()
to provide their own behavior.

-We use protected fields in Vehicle and private fields
in the subclasses to control access to data.

## C. Instructions to Compile and Run
javac *.java
java Main

## D. Screenshots
![Program Output](docs/screen/img.png)

## E. Reflection Section
Inheritance helped me reduce repeated code. The Vehicle class stores common information like brand and year. Car, Motorcycle, and Truck inherit from Vehicle.

Method overriding helped me make startEngine() and stopEngine() work differently for each vehicle. One challenge was understanding access modifiers. I learned that protected fields can be accessed by subclasses, while default access is limited to the same package.

## UML Class Diagram

![UML Diagram](docs/screen/uml-diagram.png)