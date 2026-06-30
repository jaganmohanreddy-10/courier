import java.util.Scanner;

public class CourierManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static Admin admin = new Admin();

    static ProductService productService = new ProductService();
    static CustomerService customerService = new CustomerService();
    static OrderService orderService = new OrderService();

    static Customer loggedInCustomer = null;

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("     COURIER MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Admin Login");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    customerSection();
                    break;

                case 3:
                    System.out.println("\nThank You For Using Courier Management System");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

    }

    // ================= ADMIN LOGIN =================

    public static void adminLogin() {

        System.out.print("\nEnter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (admin.login(username, password)) {

            adminMenu();

        }

    }

    // ================= ADMIN MENU =================

    public static void adminMenu() {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");

            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Update Stock");
            System.out.println("4. View Orders");
            System.out.println("5. Logout");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    productService.viewProducts();
                    break;

                case 2:

                    System.out.print("Enter Product ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price : ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock : ");
                    int stock = sc.nextInt();

                    Product product =
                            new Product(id, name, price, stock);

                    productService.addProduct(product);

                    break;

                case 3:

                    System.out.print("Enter Product ID : ");
                    int productId = sc.nextInt();

                    System.out.print("Enter New Stock : ");
                    int newStock = sc.nextInt();

                    productService.updateStock(productId, newStock);

                    break;

                case 4:

                    orderService.viewOrders();

                    break;

                case 5:

                    System.out.println("Admin Logged Out Successfully.");

                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 5);
    // ================= CUSTOMER SECTION =================
    }
    public static void customerSection() {

        int choice;

        do {

            System.out.println("\n========== CUSTOMER ==========");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    Customer customer = new Customer();
                    customer.register();

                    customerService.registerCustomer(customer);

                    break;

                case 2:

                    System.out.print("Enter Username : ");
                    String username = sc.nextLine();

                    System.out.print("Enter Password : ");
                    String password = sc.nextLine();

                    loggedInCustomer =
                            customerService.login(username, password);

                    if (loggedInCustomer != null) {

                        customerMenu();

                    }

                    break;

                case 3:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (true);

    }


    // ================= CUSTOMER MENU =================

    public static void customerMenu() {

        int choice;

        do {

            System.out.println("\n========== CUSTOMER MENU ==========");

            System.out.println("1. View Products");
            System.out.println("2. Order Product");
            System.out.println("3. Track Order");
            System.out.println("4. Logout");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    productService.viewProducts();
                    break;

                case 2:

                    System.out.print("Enter Product ID : ");
                    int productId = sc.nextInt();

                    System.out.print("Enter Quantity : ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    orderService.placeOrder(
                            loggedInCustomer,
                            productService,
                            productId,
                            quantity);

                    break;

                case 3:

                    System.out.print("Enter Tracking ID : ");
                    String trackingId = sc.nextLine();

                    orderService.trackOrder(trackingId);

                    break;

                case 4:

                    loggedInCustomer = null;

                    System.out.println("Customer Logged Out Successfully.");

                    return;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (true);
    }
    }