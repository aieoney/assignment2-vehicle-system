public class Main {
    public static void main(String[] args) {
        Driver driver = new Driver("Ailara", "888");
        Car car = new Car("Toyota", 2023, 4, "Petrol", driver);
        Motorcycle motorcycle = new Motorcycle("Porsche", 2025, true, driver);
        Truck truck = new Truck("BMW", 2014, 15.5, 3, driver);
        SportCar sportCar = new SportCar("Ferrari", 2024, 2, "Petrol", driver);

        Vehicle[] vehicles = {car, motorcycle, truck, sportCar};

        for (Vehicle vehicle: vehicles){
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            driver.displayDriverInfo();
        }

    }
}