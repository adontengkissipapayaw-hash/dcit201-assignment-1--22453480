// Name: Papa Yaw Mensah Adonteng-Kissi | Student ID: 22453480 | Question 4

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) { super(recipient, message); }

    @Override
    public String getChannel() { return "Push notification"; }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() { return 0.0; }
}
