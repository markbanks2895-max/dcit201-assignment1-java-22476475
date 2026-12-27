public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + (km * 0.8) ; // Adding a fixed surcharge of 2.0 for Trotro rides
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
    
}
