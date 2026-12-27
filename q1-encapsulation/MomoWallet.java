public class MomoWallet {
    private String ownerName;
    private final String phoneNumber;
    private  String pin;
    private double withdrawnToday;
    private int transactionCount;
    private double balance;

    public static final double DAILY_LIMIT = 500000;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number. It must be a 10-digit number.");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN. It must be a 4-digit number.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
        this.balance = 0.0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        if (!to.deposit(amount)) {
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }

        return true;
    }


    // Change PIN


    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }


    //Getters
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }


//Display the wallet information
@Override
public String toString() {
    return String.format(
        "%s (%s): GHS %.2f",
        ownerName,
        getMaskedPhone(),
        balance
    );
 }
}