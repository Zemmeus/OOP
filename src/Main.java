import java.util.ArrayList;

class Main {
    public static void main(String[] args) {

        // Create bank
        Bank bank = new Bank("Kaspi Bank", "KZ123456789012345678");

        // Create customers
        Customer c1 = new Customer(1, "Irina", "940101350000");
        Customer c2 = new Customer(2, "Elmir", "900505300111");
        Customer c3 = new Customer(3, "Aliya", "950303300222");

        // Create different account types (POLYMORPHISM)
        SavingsAccount acc1 = new SavingsAccount(c1, 101, 50000, 5.5);
        CheckingAccount acc2 = new CheckingAccount(c2, 102, 120000, 10000);
        CreditAccount acc3 = new CreditAccount(c3, 103, 0, 100000, 0);
        SavingsAccount acc4 = new SavingsAccount(c1, 104, 1700000, 6.0);

        // Add accounts to bank (POLYMORPHISM)
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(acc3);
        bank.addAccount(acc4);

        // Display bank info
        System.out.println("=== BANK INFO ===");
        System.out.println(bank);
        System.out.println();

        // Display all accounts
        System.out.println("=== ALL ACCOUNTS ===");
        bank.printAllAccounts();
        System.out.println();

        // SEARCH - find account by ID
        System.out.println("=== SEARCH ===");
        System.out.println("Find account by ID 102: " + bank.findAccountById(102));
        System.out.println();

        // FILTER - get accounts with balance >= 100000
        System.out.println("=== FILTER ===");
        ArrayList<BankAccount> richAccounts = bank.filterAccountsByBalance(100000);
        System.out.println("Accounts with balance >= 100000:");
        for (BankAccount acc : richAccounts) {
            System.out.println(acc);
        }
        System.out.println();

        // SORTING - sort accounts by balance
        System.out.println("=== SORTING ===");
        System.out.println("Before sorting:");
        bank.printAllAccounts();

        bank.sortAccountsByBalance();

        System.out.println("\nAfter sorting by balance:");
        bank.printAllAccounts();
        System.out.println();

        // POLYMORPHISM DEMO
        System.out.println("=== POLYMORPHISM DEMO ===");

        // SavingsAccount - calculate interest
        System.out.println("Savings account interest: " + acc1.CalculateInterestRate() + " tenge");

        // CheckingAccount - withdraw with overdraft
        System.out.println("Checking account before withdraw: balance = " + acc2.getBalance());
        acc2.withdraw(125000); // withdraw more than balance (use overdraft)
        System.out.println("Checking account after withdraw 125000: balance = " + acc2.getBalance());

        // CreditAccount - borrow and repay
        System.out.println("Credit account before borrow: debt = " + acc3.getDebt());
        acc3.borrow(50000);
        System.out.println("Credit account after borrow 50000: debt = " + acc3.getDebt() + ", balance = " + acc3.getBalance());
        acc3.repay(10000);
        System.out.println("Credit account after repay 10000: debt = " + acc3.getDebt() + ", balance = " + acc3.getBalance());
        System.out.println("Available credit: " + acc3.getAvailableCredit());
        System.out.println("Minimum payment: " + acc3.calculateMinimumPayment());
        System.out.println();

        // EQUALS & HASHCODE demo
        System.out.println("=== EQUALS & HASHCODE DEMO ===");
        BankAccount testAcc = new BankAccount(101, c1, 50000);
        System.out.println("acc1.equals(testAcc): " + acc1.equals(testAcc)); // compare by ID
        System.out.println("acc1.hashCode(): " + acc1.hashCode());
        System.out.println("testAcc.hashCode(): " + testAcc.hashCode());
        System.out.println();

        Customer testCustomer = new Customer(1, "Test", "111111111111");
        System.out.println("c1.equals(testCustomer): " + c1.equals(testCustomer)); // compare by ID
        System.out.println("c1.hashCode(): " + c1.hashCode());
        System.out.println("testCustomer.hashCode(): " + testCustomer.hashCode());
    }
}