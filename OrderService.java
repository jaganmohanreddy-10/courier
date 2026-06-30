import java.util.ArrayList;
import java.io.*;
public class OrderService {

    private ArrayList<Courier> orderList = new ArrayList<>();
public OrderService() {

    loadOrders();

}
public void loadOrders() {

    try {

        BufferedReader br =
                new BufferedReader(
                        new FileReader("data/orders.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            // Later we'll create Courier object

        }

        br.close();

    }

    catch (IOException e) {

        System.out.println("Orders File Not Found");

    }

}
public void saveOrder(Courier courier) {

    try {

        FileWriter fw =
                new FileWriter("data/orders.txt", true);

        fw.write(courier.getOrderId() + "," +
                courier.getTrackingId() + "," +
                courier.getCustomer().getName() + "," +
                courier.getProduct().getProductName() + "," +
                courier.getQuantity() + "," +
                courier.getTotalAmount() + "," +
                courier.getStatus() + "\n");

        fw.close();

    }

    catch (IOException e) {

        System.out.println("Error Saving Order");

    }

}
    private int orderCounter = 1001;
    private int trackingCounter = 5001;

    // Place Order
    public void placeOrder(Customer customer,
                           ProductService productService,
                           int productId,
                           int quantity) {

        Product product = productService.searchProduct(productId);

        if (product == null) {

            System.out.println("Product Not Found.");
            return;
        }

        if (!productService.checkStock(productId, quantity)) {

            System.out.println("\nItem Not Available");
            System.out.println("Available Stock : " + product.getStock());
            return;
        }

        // Reduce Stock
        productService.reduceStock(productId, quantity);

        // Generate IDs
        String orderId = generateOrderId();
        String trackingId = generateTrackingId();

        // Create Courier Order
        Courier courier = new Courier(
                orderId,
                customer,
                product,
                quantity,
                trackingId,
                "Order Confirmed"
        );

        // Save Order
        orderList.add(courier);
saveOrder(courier);

        // Display Success
        System.out.println("\n========== ORDER CONFIRMED ==========");

        System.out.println("Order ID      : " + orderId);
        System.out.println("Tracking ID   : " + trackingId);
        System.out.println("Customer      : " + customer.getName());
        System.out.println("Product       : " + product.getProductName());
        System.out.println("Quantity      : " + quantity);
        System.out.println("Total Amount  : ₹" + courier.getTotalAmount());
        System.out.println("Status        : Order Confirmed");
    }

    // Generate Order ID
    private String generateOrderId() {

        return "ORD" + orderCounter++;

    }

    // Generate Tracking ID
    private String generateTrackingId() {

        return "TRK" + trackingCounter++;

    }

    // Return all orders
    public ArrayList<Courier> getOrders() {

        return orderList;

    }
        // Track Order
    public void trackOrder(String trackingId) {

        boolean found = false;

        for (Courier courier : orderList) {

            if (courier.getTrackingId().equalsIgnoreCase(trackingId)) {

                System.out.println("\n========== TRACK ORDER ==========");

                System.out.println("Tracking ID : " + courier.getTrackingId());
                System.out.println("Order ID    : " + courier.getOrderId());
                System.out.println("Customer    : " + courier.getCustomer().getName());
                System.out.println("Product     : " + courier.getProduct().getProductName());
                System.out.println("Quantity    : " + courier.getQuantity());
                System.out.println("Amount      : ₹" + courier.getTotalAmount());
                System.out.println("Status      : " + courier.getStatus());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Tracking ID Not Found.");
        }
    }


    // View All Orders (Admin)
    public void viewOrders() {

        if (orderList.isEmpty()) {

            System.out.println("No Orders Available.");
            return;
        }

        System.out.println("\n========== ALL ORDERS ==========");

        for (Courier courier : orderList) {

            courier.displayOrder();
            System.out.println("--------------------------------");
        }
    }


    // Search Order by Tracking ID
    public Courier searchOrder(String trackingId) {

        for (Courier courier : orderList) {

            if (courier.getTrackingId().equalsIgnoreCase(trackingId)) {

                return courier;
            }
        }

        return null;
    }


    // Update Courier Status
    public void updateStatus(String trackingId, String newStatus) {

        Courier courier = searchOrder(trackingId);

        if (courier == null) {

            System.out.println("Tracking ID Not Found.");
            return;
        }

        courier.setStatus(newStatus);

        System.out.println("Courier Status Updated Successfully.");
        System.out.println("Current Status : " + courier.getStatus());
    }


    // Total Revenue
    public double getTotalRevenue() {

        double revenue = 0;

        for (Courier courier : orderList) {

            revenue += courier.getTotalAmount();
        }

        return revenue;
    }


    // Total Orders
    public int totalOrders() {

        return orderList.size();
    }


    // Display Revenue Report
    public void revenueReport() {

        System.out.println("\n========== REVENUE REPORT ==========");
        System.out.println("Total Orders  : " + totalOrders());
        System.out.println("Total Revenue : ₹" + getTotalRevenue());
    }
}