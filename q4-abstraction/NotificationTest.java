// Name: Nsiah Priscilla Owusuwaa | Student ID: 22450985 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration has been completed successfully."));
        service.add(new EmailNotification("student@example.com",
                "Your course registration details are available."));
        service.add(new PushNotification("tok_123456789",
                "You have a new notice from the faculty."));
        service.add(new SmsNotification("12345",
                "This notification has an invalid phone number."));

        StringBuilder longMessage = new StringBuilder();
        for (int i = 1; i <= 170; i++) {
            longMessage.append("A");
        }
        service.add(new SmsNotification("0557654321", longMessage.toString()));

        System.out.println("Sending notifications:");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n",
                totalCost);

        System.out.println("\nScheduling eligible notifications:");
        service.scheduleAll("2026-12-25 09:00");
    }
}
