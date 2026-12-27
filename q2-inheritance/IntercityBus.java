public class IntercityBus extends Vehicle {
    private String route;
    private double distance;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String route, double distance) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
        this.distance = distance;
    }

    public String getRoute() {
        return route;
    }

    public double getDistance() {
        return distance;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + (km * 1.2); // Adding a fixed surcharge of 1.2 for Intercity Bus rides
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route + " | Distance: " + distance + " km";
    }
    
}
