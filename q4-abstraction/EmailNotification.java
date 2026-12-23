// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int at = getRecipient().indexOf('@');
        return at >= 0 && getRecipient().indexOf('.', at + 1) > at;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + getRecipient() + " at " + dateTime;
    }
}
