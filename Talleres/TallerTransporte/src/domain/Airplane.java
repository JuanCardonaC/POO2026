package domain;

/**
 * Represents an Airplane transport service.
 */
public class Airplane extends TransportService {
    private double baseFare;
    private double luggageWeight;
    private double ratePerKg;

    /**
     * Constructs an Airplane service.
     *
     * @param id            unique service identifier
     * @param baseFare      base fare
     * @param luggageWeight luggage weight in kilograms
     * @param ratePerKg     rate per kilogram of luggage
     */
    public Airplane(String id, double baseFare, double luggageWeight, double ratePerKg) {
        super(id);
        setBaseFare(baseFare);
        setLuggageWeight(luggageWeight);
        setRatePerKg(ratePerKg);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    public double getLuggageWeight() {
        return luggageWeight;
    }

    public void setLuggageWeight(double luggageWeight) {
        validateNonNegative(luggageWeight, "Luggage weight");
        this.luggageWeight = luggageWeight;
    }

    public double getRatePerKg() {
        return ratePerKg;
    }

    public void setRatePerKg(double ratePerKg) {
        validateNonNegative(ratePerKg, "Rate per kilogram");
        this.ratePerKg = ratePerKg;
    }

    @Override
    public double calculateFare() {
        return baseFare + (luggageWeight * ratePerKg);
    }

    @Override
    public String getServiceType() {
        return "Airplane";
    }

    @Override
    public String getFareBreakdown() {
        return String.format("$%.2f (base) + (%.2f kg * $%.2f/kg) = $%.2f",
                baseFare, luggageWeight, ratePerKg, calculateFare());
    }

    @Override
    public String toString() {
        return String.format("%s | Base fare: $%.2f | Luggage: %.2f kg | Rate/kg: $%.2f",
                super.toString(), baseFare, luggageWeight, ratePerKg);
    }
}
