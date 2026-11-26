package domain;

/**
 * Abstract class for distance-based transport services that also include a base fare.
 */
public abstract class BaseFareDistanceService extends DistanceTransportService {
    private double baseFare;

    /**
     * Constructs a transport service with a base fare and distance-based charge.
     *
     * @param id        unique service identifier
     * @param distance  distance in kilometers
     * @param ratePerKm rate per kilometer
     * @param baseFare  base fare
     */
    public BaseFareDistanceService(String id, double distance, double ratePerKm, double baseFare) {
        super(id, distance, ratePerKm);
        setBaseFare(baseFare);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    @Override
    public double calculateFare() {
        return baseFare + super.calculateFare();
    }

    @Override
    public String toString() {
        return String.format("%s | Base fare: $%.2f", super.toString(), baseFare);
    }
}
