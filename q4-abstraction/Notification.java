// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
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

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: Invalid recipient " + recipient;
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return getChannel() + " | To: " + recipient
                + " | Message: " + preview
                + " | Cost: " + String.format("GHS %.2f", getCost());
    }
}