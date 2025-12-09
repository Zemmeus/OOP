public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank("Kaspi Bank", "KZ123456789");

        Customer c1 = new Customer(1, "Irina", "940101350000");
        Customer c2 = new Customer(2, "Elmir", "900505300111");

        BankAccount acc1 = new BankAccount(101, c1.getId(), 50000);
        BankAccount acc2 = new BankAccount(102, c2.getId(), 120000);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        System.out.println("----------------------------------------");

        System.out.println(bank);

        System.out.println("----------------------------------------");

        System.out.println("All accounts:");
        bank.printAllAccounts();

        System.out.println("----------------------------------------");

        System.out.println("Find account 101 → " + bank.findAccountById(101));

        System.out.println("----------------------------------------");
    }
}
