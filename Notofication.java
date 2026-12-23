// Name: Papa Yaw Mensah Adonteng-Kissi | Student ID: 22453480 | Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) { super(recipient, message); }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) return false;
        int at = getRecipient().indexOf('@');
        return at >= 0 && getRecipient().indexOf('.', at + 1) > at + 1;
    }

    @Override
    public double getCost() { return 0.0; }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + getRecipient() + " at " + dateTime + ".";
    }
}
