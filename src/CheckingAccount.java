public class CheckingAccount extends BankAccount {
    private double overdraftLimit;


    public CheckingAccount(Customer owner, int id, double balance, double overdraftLimit) {
        super(id, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }


    // Functions
    public boolean withdraw(double amount) {
        if (amount < 0) {
            return false;
        }
        if (amount > getBalance()+overdraftLimit) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    public boolean canWithdraw(double amount) {
        if (amount < 0) {
            return false;
        }
        return !(amount > getBalance() + overdraftLimit);
    }


    // Getters and Setters
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "id=" + getId() +
                ", ownerId=" + getOwner().getId() +
                ", balance=" + getBalance() +
                ", overdraftLimit=" + overdraftLimit +
                "}";
    }
}
