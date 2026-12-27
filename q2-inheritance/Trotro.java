public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public double calculateFare(double km) {
        double fare = super.baseFare + (0.80 * km);
        return fare;
    }

    public String getDetails() {
        return super.getDetails() + " Route: " + this.route;
    }

}
