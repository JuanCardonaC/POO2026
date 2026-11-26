package domain;

/**
 * Represents a Bus transport service.
 */
public class Bus extends TransportService {
    private int passengers;
    private double farePerPassenger;

    /**
     * Constructs a Bus service.
     *
     * @param id               unique service identifier
     * @param passengers       number of passengers
     * @param farePerPassenger fixed fare per passenger
     */
    public Bus(String id, int passengers, double farePerPassenger) {
        super(id);
        setPassengers(passengers);
        setFarePerPassenger(farePerPassenger);
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        validatePositive(passengers, "Number of passengers");
        this.passengers = passengers;
    }

    public double getFarePerPassenger() {
        return farePerPassenger;
    }

    public void setFarePerPassenger(double farePerPassenger) {
        validateNonNegative(farePerPassenger, "Fare per passenger");
        this.farePerPassenger = farePerPassenger;
    }

    @Override
    public double calculateFare() {
        return passengers * farePerPassenger;
    }

    @Override
    public String getServiceType() {
        return "Bus";
    }

    @Override
    public String getFareBreakdown() {
        return String.format("%d passengers * $%.2f = $%.2f",
                passengers, farePerPassenger, calculateFare());
    }

    @Override
    public String toString() {
        return String.format("%s | Passengers: %d | Fare/passenger: $%.2f",
                super.toString(), passengers, farePerPassenger);
    }
}
