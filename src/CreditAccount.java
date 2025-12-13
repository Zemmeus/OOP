public class CreditAccount extends BankAccount {
    private double creditLimit;
    private double debt;

    public CreditAccount(Customer owner, int id, double balance, double creditLimit, double debt) {
        super(id, owner, balance);
        this.creditLimit = creditLimit;
        this.debt = debt;
    }


    // Functions
    public boolean borrow(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (debt + amount > creditLimit) {
            return false;
        }
        debt += amount;
        setBalance(getBalance() + amount);
        return true;
    }

    public boolean repay(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > debt) {
            return false;
        }
        debt -= amount;
        setBalance(getBalance() - amount);
        return true;
    }

    public double getAvailableCredit() {
        return creditLimit - debt;
    }

    public double calculateMinimumPayment() {
        return debt * 0.05;
    }

    public boolean isOverLimit() {
        return debt > creditLimit;
    }


    // Getters and Setters
    public double getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(double creditLimit) {
        if (creditLimit < 0) {
            throw new IllegalArgumentException("Credit limit cannot be negative");
        }
        this.creditLimit = creditLimit;
    }

    public double getDebt() {
        return debt;
    }

    public void setDebt(double debt) {
        if (debt < 0) {
            throw new IllegalArgumentException("Debt cannot be negative");
        }
        this.debt = debt;
    }


    @Override
    public String toString() {
        return "CreditAccount{" +
                "id=" + getId() +
                ", ownerId=" + getOwner().getId() +
                ", balance=" + getBalance() +
                ", creditLimit=" + creditLimit +
                ", debt=" + debt +
                ", availableCredit=" + getAvailableCredit() +
                "}";
    }

}