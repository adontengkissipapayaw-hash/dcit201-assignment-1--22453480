// Name: Papa Yaw Mensah Adonteng-Kissi  | Student ID: 22453480| Question 4

abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();
}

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

