// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your exam starts at 9 AM."));
        service.add(new EmailNotification("ama@example.com", "Your results are ready."));
        service.add(new PushNotification("tok_12345678", "Class starts soon."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));

        String longMessage = "Dear student, the registration period is now open. "
                + "Please visit the faculty office to complete your registration. "
                + "Bring your student ID and your course form. "
                + "The office will be open from Monday to Friday this week.";

        service.add(new SmsNotification("0551234567", longMessage));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("Scheduled notifications");
        service.scheduleAll("2026-12-22 09:00");
        service.scheduleAll("2026-12-30 09:00");
    }
}
