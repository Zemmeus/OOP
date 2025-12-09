public class BankAccount {
    private int id;
    private int ownerId;
    private double balance;

    public BankAccount(int id, int ownerId, double balance) {
        this.id = id;
        this.ownerId = ownerId;
        this.balance = balance;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" + "id=" + id + ", ownerId=" + ownerId + ", balance=" + balance + "}";
    }
}
