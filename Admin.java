public class Admin extends User {

    private final String adminUsername = "admin";
    private final String adminPassword = "admin123";

    public boolean login(String username, String password) {

        if (adminUsername.equals(username)
                && adminPassword.equals(password)) {

            System.out.println("Admin Login Successful");
            return true;
        }

        System.out.println("Invalid Admin Credentials");
        return false;
    }

    public void adminMenu() {

        System.out.println();
        System.out.println("========== ADMIN MENU ==========");
        System.out.println("1. View Products");
        System.out.println("2. Add Product");
        System.out.println("3. Update Stock");
        System.out.println("4. View Orders");
        System.out.println("5. Logout");
    }

    public void addProduct() {

        System.out.println("Product Added Successfully");
    }

    public void updateStock() {

        System.out.println("Stock Updated Successfully");
    }

    public void viewOrders() {

        System.out.println("Displaying All Orders...");
    }
}
