public class VehicleTest {
    public static void main(String[] args) {
        Vehicle [] vehicles = {
            new Trotro("FF-9234-20", 15, 5.0, "Accra-Kumasi"),
            new Taxi("AA-1678-20", 10.0, true),
            new IntercityBus("BB-2012-20", 50, 15.0, "Intercity Express"),
            new VipBus("EE-8456-20", 30, 20.0, true)
        };

        double km = 20;
        for (Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.1f km: GH₵ %.2f%n", km, v.calculateFare(km));
    }
}
}