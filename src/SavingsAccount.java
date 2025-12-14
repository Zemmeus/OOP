public class SavingsAccount extends BankAccount {
    private double interestRate;


    public SavingsAccount(Customer owner, int id, double balance, double interestRate) {
        super(id, owner, balance);
        this.interestRate = interestRate;
    }


    // Functions
    public double CalculateInterestRate() {
        return getBalance() * interestRate / 100;
    } 


    // Getters and Setters
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }



    @Override
    public String toString() {
        return "SavingsAccount{" +
                "id=" + getId() +
                ", ownerId=" + getOwner().getId() +
                ", balance=" + getBalance() +
                ", interestRate=" + interestRate + "%" +
                "}";
    }

}
