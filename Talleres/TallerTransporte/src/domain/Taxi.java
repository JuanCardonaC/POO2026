package domain;

/**
 * Represents a Taxi transport service.
 */
public class Taxi extends BaseFareDistanceService {

    /**
     * Constructs a Taxi service.
     *
     * @param id        unique service identifier
     * @param distance  distance in kilometers
     * @param ratePerKm rate per kilometer
     * @param baseFare  base fare
     */
    public Taxi(String id, double distance, double ratePerKm, double baseFare) {
        super(id, distance, ratePerKm, baseFare);
    }

    @Override
    public String getServiceType() {
        return "Taxi";
    }

    @Override
    public String getFareBreakdown() {
        return String.format("$%.2f (base) + (%.2f km * $%.2f/km) = $%.2f",
                getBaseFare(), getDistance(), getRatePerKm(), calculateFare());
    }
}
