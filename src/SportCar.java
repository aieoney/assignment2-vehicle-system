public class SportCar extends Car{
    public SportCar(String brand, int year, int doors, String fuelType, Driver driver) {
        super(brand, year, doors, fuelType, driver);
    }
    @Override
    public void startEngine() {
        System.out.println("Sports car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Sports car engine stopped");
    }
}
