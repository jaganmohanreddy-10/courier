public class Order {

    private String orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    public Order(String orderId,
                 Customer customer,
                 Product product,
                 int quantity) {

        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = quantity * product.getPrice();
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void displayOrder() {

        System.out.println();
        System.out.println("========== ORDER DETAILS ==========");

        System.out.println("Order ID      : " + orderId);
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Product       : " + product.getProductName());
        System.out.println("Quantity      : " + quantity);
        System.out.println("Total Amount  : ₹" + totalAmount);
    }
}