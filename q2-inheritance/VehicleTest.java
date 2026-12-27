// Name: Elim Abeiku Aduayaw
// Student ID: 22462691
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2345-23", 18, 3.0, "Madina - Circle"),
            new Taxi("GE-3456-22", 10.0, true),
            new Taxi("GN-4567-21", 10.0, false),
            new IntercityBus("AS-5678-24", 50, 40.0, "STC"),
            new VipBus("GW-6789-25", 30, 40.0, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }

        IntercityBus bus = new IntercityBus("AS-5678-24", 50, 40.0, "STC");
        System.out.println("Registration: " + bus.getRegistrationNumber());
        System.out.println("Capacity: " + bus.getCapacity());
        System.out.println("Company: " + bus.getCompany());
    }
}
