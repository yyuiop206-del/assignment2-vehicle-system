public class Main {
    public static void main(String[] args) {
        // 1. Create vehicle objects
        Car car = new Car("Toyota Camry", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2022, false);
        Truck truck = new Truck("Volvo FH16", 2021, 18.5, 4);

        // 2. Create Driver objects
        Driver driver1 = new Driver("Aidos Nurlybekov", "KZ-482910");
        Driver driver2 = new Driver("Elena Petrova", "KZ-993012");

        // 3. Assign drivers to vehicles (aggregation)
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // 4. Store all vehicles in an array of Vehicle
        Vehicle[] vehicles = {car, motorcycle, truck};

        // 5 & 6. Process each vehicle via a loop
        System.out.println("=== Vehicle Management System Report ===\n");
        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;
            }
            v.startEngine();
            v.displayInfo();
            v.displayAssignedDriver();
            v.stopEngine();
            System.out.println("----------------------------------------");
        }
    }
}
