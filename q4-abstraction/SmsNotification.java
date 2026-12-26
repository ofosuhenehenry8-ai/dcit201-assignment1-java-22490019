// Henry Ofosuhene 22490019 q4-abstraction
public class SmsNotification extends Notification implements Schedulable {
    private static final int SEGMENT_LENGTH = 160;
    private static final double COST_PER_SEGMENT = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        // a 0 followed by exactly 9 more digits
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // integer division that rounds up
        int segments = (getMessage().length() + SEGMENT_LENGTH - 1) / SEGMENT_LENGTH;
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
