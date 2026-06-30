public class Courier extends Order {

    private String trackingId;
    private String status;

    public Courier(String orderId,
                   Customer customer,
                   Product product,
                   int quantity,
                   String trackingId,
                   String status) {

        super(orderId, customer, product, quantity);

        this.trackingId = trackingId;
        this.status = status;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void trackCourier() {

        System.out.println();
        System.out.println("========== TRACK COURIER ==========");

        System.out.println("Tracking ID : " + trackingId);
        System.out.println("Status      : " + status);
    }

    @Override
    public void displayOrder() {

        super.displayOrder();

        System.out.println("Tracking ID  : " + trackingId);
        System.out.println("Order Status : " + status);
    }
}