// Henry Ofosuhene 22490019 q4-abstraction
public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel follows the same sending steps
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;
        return String.format("%s to %s: %s (cost: GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}
