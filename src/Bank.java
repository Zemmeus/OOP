import java.util.ArrayList;

public class Bank {
    private String name;
    private String iban;
    private final ArrayList<BankAccount> accounts;

    public Bank(String name, String iban) {
        this.name = name;
        this.iban = iban;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public BankAccount findAccountById(int id) {
        for (BankAccount acc : accounts) {
            if (acc.getId() == id) return acc;
        }
        return null;
    }

    public void printAllAccounts() {
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", iban='" + iban + '\'' +
                ", accounts=" + accounts.size() +
                "}";
    }
}
