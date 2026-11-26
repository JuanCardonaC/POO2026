package domain;

/**
 * Represents a Train transport service.
 */
public class Train extends DistanceTransportService {
    private double railwayFee;

    /**
     * Constructs a Train service.
     *
     * @param id         unique service identifier
     * @param distance   distance in kilometers
     * @param ratePerKm  rate per kilometer
     * @param railwayFee fixed railway service fee
     */
    public Train(String id, double distance, double ratePerKm, double railwayFee) {
        super(id, distance, ratePerKm);
        setRailwayFee(railwayFee);
    }

    public double getRailwayFee() {
        return railwayFee;
    }

    public void setRailwayFee(double railwayFee) {
        validateNonNegative(railwayFee, "Railway fee");
        this.railwayFee = railwayFee;
    }

    @Override
    public double calculateFare() {
        return super.calculateFare() + railwayFee;
    }

    @Override
    public String getServiceType() {
        return "Train";
    }

    @Override
    public String getFareBreakdown() {
        return String.format("(%.2f km * $%.2f/km) + $%.2f (railway) = $%.2f",
                getDistance(), getRatePerKm(), railwayFee, calculateFare());
    }

    @Override
    public String toString() {
        return String.format("%s | Railway fee: $%.2f", super.toString(), railwayFee);
    }
}
