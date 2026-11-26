package domain;

/**
 * Abstract base class representing a passenger transport service.
 */
public abstract class TransportService {
    private String id;

    /**
     * Constructs a transport service with a unique identifier.
     *
     * @param id unique service identifier
     */
    public TransportService(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Service ID cannot be null or empty.");
        }
        this.id = id.trim();
    }

    /**
     * Validates that a numeric value is non-negative.
     *
     * @param value     value to validate
     * @param fieldName field label for the error message
     */
    protected void validateNonNegative(double value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative.");
        }
    }

    /**
     * Validates that an integer value is strictly positive.
     *
     * @param value     value to validate
     * @param fieldName field label for the error message
     */
    protected void validatePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero.");
        }
    }

    /**
     * Calculates the total fare for this transport service.
     *
     * @return calculated fare
     */
    public abstract double calculateFare();

    /**
     * Returns the specific type name of this transport service.
     *
     * @return service type name
     */
    public abstract String getServiceType();

    /**
     * Returns a human-readable breakdown of how the fare is calculated.
     *
     * @return fare calculation breakdown
     */
    public abstract String getFareBreakdown();

    @Override
    public String toString() {
        return String.format("ID: %s | Type: %s", id, getServiceType());
    }
}
