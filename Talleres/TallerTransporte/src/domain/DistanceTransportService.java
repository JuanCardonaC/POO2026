package domain;

/**
 * Abstract class for transport services that charge based on distance traveled.
 */
public abstract class DistanceTransportService extends TransportService {
    private double distance;
    private double ratePerKm;

    /**
     * Constructs a distance-based transport service.
     *
     * @param id        unique service identifier
     * @param distance  distance in kilometers
     * @param ratePerKm rate per kilometer
     */
    public DistanceTransportService(String id, double distance, double ratePerKm) {
        super(id);
        setDistance(distance);
        setRatePerKm(ratePerKm);
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        validateNonNegative(distance, "Distance");
        this.distance = distance;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        validateNonNegative(ratePerKm, "Rate per kilometer");
        this.ratePerKm = ratePerKm;
    }

    @Override
    public double calculateFare() {
        return distance * ratePerKm;
    }

    @Override
    public String toString() {
        return String.format("%s | Distance: %.2f km | Rate/km: $%.2f",
                super.toString(), distance, ratePerKm);
    }
}
