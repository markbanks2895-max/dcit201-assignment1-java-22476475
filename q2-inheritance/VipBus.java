public class VipBus extends Vehicle {
    private final boolean hasWiFi;

        public VipBus(String registrationNumber, int capacity, double baseFare, boolean hasWiFi) {
        super(registrationNumber, capacity, baseFare);
        this.hasWiFi = hasWiFi;
        }

        @Override
        public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km); // Adding a fixed surcharge of 1.5 for VIP Bus rides
        }
    }
}
