package domain;

/**
 * Represents a Boat transport service.
 */
public class Boat extends BaseFareDistanceService {
    private double boardingFee;

    /**
     * Constructs a Boat service.
     *
     * @param id          unique service identifier
     * @param distance    distance in kilometers
     * @param ratePerKm   rate per kilometer
     * @param baseFare    base fare
     * @param boardingFee fixed boarding fee
     */
    public Boat(String id, double distance, double ratePerKm, double baseFare, double boardingFee) {
        super(id, distance, ratePerKm, baseFare);
        setBoardingFee(boardingFee);
    }

    public double getBoardingFee() {
        return boardingFee;
    }

    public void setBoardingFee(double boardingFee) {
        validateNonNegative(boardingFee, "Boarding fee");
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateFare() {
        return super.calculateFare() + boardingFee;
    }

    @Override
    public String getServiceType() {
        return "Boat";
    }

    @Override
    public String getFareBreakdown() {
        return String.format("$%.2f (base) + (%.2f km * $%.2f/km) + $%.2f (boarding) = $%.2f",
                getBaseFare(), getDistance(), getRatePerKm(), boardingFee, calculateFare());
    }

    @Override
    public String toString() {
        return String.format("%s | Boarding fee: $%.2f", super.toString(), boardingFee);
    }
}
