import java.util.ArrayList;
import java.io.*;
public class CustomerService {

    private ArrayList<Customer> customerList = new ArrayList<>();
    // Register Customer
    public CustomerService() {

    loadCustomers();
    }
public void loadCustomers() {

    try {

        BufferedReader br = new BufferedReader(
                new FileReader("data/customers.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Customer customer = new Customer(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    data[3],
                    data[4],
                    data[5],
                    data[6]);

            customerList.add(customer);

        }

        br.close();

    } catch (IOException e) {

        // Ignore if file doesn't exist or is empty

    }

}
    public void registerCustomer(Customer customer) {

    // Check if username already exists
    for (Customer c : customerList) {
        if (c.getUsername().equals(customer.getUsername())) {
            System.out.println("Username already exists. Please choose another username.");
            return;
        }
    }

    customerList.add(customer);

    saveCustomer(customer);   // Save to file

    System.out.println("Customer Registered Successfully.");
}

    // Customer Login
    public Customer login(String username, String password) {

        for (Customer customer : customerList) {

            if (customer.getUsername().equals(username)
                    && customer.getPassword().equals(password)) {

                System.out.println("Login Successful.");
                return customer;
            }
        }

        System.out.println("Invalid Username or Password.");
        return null;
    }

    // View All Customers (Admin)
    public void viewCustomers() {

        if (customerList.isEmpty()) {

            System.out.println("No Customers Registered.");
            return;
        }

        System.out.println("\n========== CUSTOMER LIST ==========");

        for (Customer customer : customerList) {

            customer.displayProfile();
            System.out.println("----------------------------");
        }
    }

    // Search Customer by Username
    public Customer searchCustomer(String username) {

        for (Customer customer : customerList) {

            if (customer.getUsername().equals(username)) {

                return customer;
            }
        }

        return null;
    }

    // Display Customer Profile
    public void displayCustomerProfile(Customer customer) {

        if (customer != null) {

            customer.displayProfile();

        } else {

            System.out.println("Customer Not Found.");
        }
    }

    // Total Customers
    public int totalCustomers() {

        return customerList.size();
    }
    public void saveCustomer(Customer customer) {

    try {

        FileWriter fw = new FileWriter("data/customers.txt", true);

        fw.write(customer.getUserId() + "," +
                 customer.getName() + "," +
                 customer.getMobile() + "," +
                 customer.getEmail() + "," +
                 customer.getAddress() + "," +
                 customer.getUsername() + "," +
                 customer.getPassword() + "\n");

        fw.close();

    } catch (IOException e) {

        System.out.println("Error Saving Customer");
        e.printStackTrace();

    }

}
}