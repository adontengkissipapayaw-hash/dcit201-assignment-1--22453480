// Name: Papa Yaw Mensah Adonteng-Kissi | Student ID: 22453480 | Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) totalCost += notification.getCost();
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable schedulable) {
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
