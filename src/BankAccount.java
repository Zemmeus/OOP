public class BankAccount {
    private int id;
    private Customer owner;
    private double balance;

    public BankAccount(int id, Customer owner, double balance) {
        setId(id);
        setOwner(owner);
        setBalance(balance);
    }


    //Functions
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        setBalance(getBalance() + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > getBalance()) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }


    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" + "id=" + id + ", ownerId=" + owner.getId() + ", balance=" + balance + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (!(obj instanceof BankAccount other)) return false; // изменено

        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.valueOf(id).hashCode();
    }
}
