import java.sql.SQLException;
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        testDatabase();
    }

    public static void testDatabase() {
        try {
            System.out.println("=== DATABASE OPERATIONS ===");

            // CREATE
            System.out.println("1. Creating customers...");
            Customer c1 = new Customer(0, "Irina", "940101350080");
            Customer c2 = new Customer(0, "Elmir", "900505300111");
            DatabaseManager.insertCustomer(c1);
            DatabaseManager.insertCustomer(c2);
            System.out.println("Created: " + c1);
            System.out.println("Created: " + c2);

            // READ
            System.out.println("2. Reading all customers...");
            ArrayList<Customer> customers = DatabaseManager.getAllCustomers();
            for (Customer c : customers) {
                System.out.println(c);
            }

            // UPDATE
            System.out.println("3. Updating customer...");
            c1.setName("Irina Updated");
            DatabaseManager.updateCustomer(c1);
            System.out.println("Updated: " + c1);

            // DELETE
            System.out.println("4. Deleting customer...");
            DatabaseManager.deleteCustomer(c2.getId());
            System.out.println("Deleted customer with id: " + c2.getId());

            // READ again
            System.out.println("5. Final list:");
            customers = DatabaseManager.getAllCustomers();
            for (Customer c : customers) {
                System.out.println(c);
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}