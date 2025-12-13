import java.util.ArrayList;

public class Bank {
    private int id;
    private String name;
    private String iban;
    private final ArrayList<BankAccount> accounts;

    public Bank(String name, String iban) {
        this.name = name;
        setIban(iban);
        this.accounts = new ArrayList<>();
    }


    // Functions
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public BankAccount findAccountById(int id) {
        for (BankAccount acc : accounts) {
            if (acc.getId() == id) return acc;
        }
        return null;
    }

    public Customer findCustomerByName(String name) {
        for (BankAccount acc : accounts) {
            if (acc.getOwner().getName().equalsIgnoreCase(name)) {
                return acc.getOwner();
            }
        }
        return null;
    }

    public Customer findCustomerByIIN(String IIN) {
        for (BankAccount acc : accounts) {
            if (acc.getOwner().getIIN().equals(IIN)) {
                return acc.getOwner();
            }
        }
        return null;
    }

    public ArrayList<BankAccount> filterAccountsByBalance(double balance) {
        ArrayList<BankAccount> filteredAccounts = new ArrayList<>();
        for (BankAccount acc : accounts) {
            if (acc.getBalance() >= balance) {
                filteredAccounts.add(acc);
            }
        }
        return filteredAccounts;
    }

    public void printAllAccounts() {
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    public void sortAccountsByBalance() {
        accounts.sort((acc1, acc2) -> Double.compare(acc1.getBalance(), acc2.getBalance()));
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
        if (iban.length() != 20) {throw new IllegalArgumentException("IIN must be 20 characters long");}
        this.iban = iban;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", iban='" + iban + '\'' +
                ", accounts=" + accounts.size() +
                "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}
        if (obj == null) {return false;}
        if (getClass() != obj.getClass()) {return false;}

        Bank other = (Bank) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.valueOf(id).hashCode();
    }
}
