// Name: Papa Yaw Mensah Adonteng-Kissi | Student ID: 22453480 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-2000-24", 18, 3.00, "Madina - Circle"),
            new Taxi("GR-3000-24", 8.00, true),
            new IntercityBus("GR-4000-24", 50, 20.00, "Swift Transport"),
            new VipBus("GR-5000-24", 30, 30.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}

