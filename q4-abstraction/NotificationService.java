// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0;

        for (Notification notification : notifications) {
            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                total = total + notification.getCost();
            }
        }

        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable) {
                Schedulable scheduled = (Schedulable) notification;
                System.out.println(scheduled.schedule(dateTime));
            }
        }
    }
}

