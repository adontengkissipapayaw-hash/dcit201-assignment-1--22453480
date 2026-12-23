// Name: Papa Yaw Mensah Adonteng-Kissi | Student ID: 22453480 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your appointment is confirmed. Please arrive ten minutes early."));
        service.add(new EmailNotification("student@example.com", "Your examination timetable is now available."));
        service.add(new PushNotification("tok_1234567890", "You have a new message."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));
        service.add(new SmsNotification("0551234567", "This is a long SMS message. ".repeat(8)));

        System.out.println("Send results:");
        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling results:");
        service.scheduleAll("2026-12-22 09:00");
    }
}
