// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 2: Inheritance
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[5];

        vehicles[0] = new Trotro("GR-1234-24", 15, 5.00, "Accra - Tema");
        vehicles[1] = new Taxi("GT-5678-24", 10.00, true);
        vehicles[2] = new IntercityBus("AS-2345-24", 45, 20.00, "City Express");
        vehicles[3] = new VipBus("GR-6789-24", 30, 30.00, "Royal Travel", true);
        vehicles[4] = new Vehicle("GR-0001-24", 12, 5.00);

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicles[i].calculateFare(20));
            System.out.println();
        }
    }
}
