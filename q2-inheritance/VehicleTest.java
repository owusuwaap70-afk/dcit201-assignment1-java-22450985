// Name: Nsiah Priscilla Owusuwaa | Student ID: 22450985 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-26", 20, 5.00),
            new Trotro("GR-1234-24", 15, 3.00, "Legon - Madina"),
            new Taxi("GR-2222-25", 8.00, true),
            new IntercityBus("GR-3333-25", 45, 20.00, "ABC Transport"),
            new VipBus("GR-4444-25", 30, 35.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n",
                    vehicle.calculateFare(20));
        }
    }
}
