// Name: Papa Yaw Mensah Adonteng-KIssi | Student ID: 22453480 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0557654321", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(500, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Successful transfer: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + kojo.withdraw(10000, "5678"));
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}

class MoMoWallet {
    private static final double DAILY_LIMIT = 5000;

    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double dailyOutflow;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty");
        }
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must contain 10 digits and start with 0");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!isValidOutflow(amount, enteredPin)) return false;
        balance -= amount;
        dailyOutflow += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
        if (recipient == null || recipient == this || !isValidOutflow(amount, enteredPin)) return false;
        balance -= amount;
        dailyOutflow += amount;
        recipient.balance += amount;
        transactionCount++;
        recipient.transactionCount++;
        return true;
    }

    private boolean isValidOutflow(double amount, String enteredPin) {
        return amount > 0 && pin.equals(enteredPin) && amount <= balance
                && dailyOutflow + amount <= DAILY_LIMIT;
    }

    public boolean changePin(String currentPin, String newPin) {
        if (!pin.equals(currentPin) || newPin == null || !newPin.matches("\\d{4}")) return false;
        pin = newPin;
        return true;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return "MoMoWallet{owner='" + ownerName + "', phone='" + phoneNumber
                + "', balance=" + balance + "}";
    }
}
