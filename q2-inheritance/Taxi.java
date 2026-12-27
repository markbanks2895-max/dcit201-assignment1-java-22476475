public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String registrationNumber,  double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare *1.20 : fare; 
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + airConditioned;
    }
}
