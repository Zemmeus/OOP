import com.sun.net.httpserver.*;
import com.google.gson.Gson;
import java.io.*;
import java.net.InetSocketAddress;
import java.sql.SQLException;
import java.util.*;

public class SimpleRestAPI {
    private static final Gson gson = new Gson();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // GET /customers
        server.createContext("/customers", exchange -> {
            if ("GET".equals(exchange.getRequestMethod())) {
                handleGetAllCustomers(exchange);
            } else if ("POST".equals(exchange.getRequestMethod())) {
                handleCreateCustomer(exchange);
            } else {
                sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
            }
        });

        // GET /customers/{id}
        server.createContext("/customers/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");

            if (parts.length == 3) {
                int id = Integer.parseInt(parts[2]);

                if ("GET".equals(exchange.getRequestMethod())) {
                    handleGetCustomerById(exchange, id);
                } else if ("PUT".equals(exchange.getRequestMethod())) {
                    handleUpdateCustomer(exchange, id);
                } else if ("DELETE".equals(exchange.getRequestMethod())) {
                    handleDeleteCustomer(exchange, id);
                } else {
                    sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                }
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("REST API started on http://localhost:8080");
        System.out.println("Try: http://localhost:8080/customers");
    }

    // GET all customers
    private static void handleGetAllCustomers(HttpExchange exchange) throws IOException {
        try {
            ArrayList<Customer> customers = DatabaseManager.getAllCustomers();
            String json = gson.toJson(customers);
            sendResponse(exchange, 200, json);
        } catch (SQLException e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // GET customer by ID
    private static void handleGetCustomerById(HttpExchange exchange, int id) throws IOException {
        try {
            Customer customer = DatabaseManager.getCustomerById(id);
            if (customer == null) {
                sendResponse(exchange, 404, "{\"error\":\"Customer not found\"}");
            } else {
                String json = gson.toJson(customer);
                sendResponse(exchange, 200, json);
            }
        } catch (SQLException e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // POST - create customer
    private static void handleCreateCustomer(HttpExchange exchange) throws IOException {
        try {
            String body = new String(exchange.getRequestBody().readAllBytes());
            Customer customer = gson.fromJson(body, Customer.class);
            DatabaseManager.insertCustomer(customer);
            String json = gson.toJson(customer);
            sendResponse(exchange, 201, json);
        } catch (SQLException e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            sendResponse(exchange, 400, "{\"error\":\"Invalid data\"}");
        }
    }

    // PUT - update customer
    private static void handleUpdateCustomer(HttpExchange exchange, int id) throws IOException {
        try {
            String body = new String(exchange.getRequestBody().readAllBytes());
            Customer customer = gson.fromJson(body, Customer.class);
            customer.setId(id);
            DatabaseManager.updateCustomer(customer);
            String json = gson.toJson(customer);
            sendResponse(exchange, 200, json);
        } catch (SQLException e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            sendResponse(exchange, 400, "{\"error\":\"Invalid data\"}");
        }
    }

    // DELETE customer
    private static void handleDeleteCustomer(HttpExchange exchange, int id) throws IOException {
        try {
            DatabaseManager.deleteCustomer(id);
            sendResponse(exchange, 200, "{\"message\":\"Customer deleted\"}");
        } catch (SQLException e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}