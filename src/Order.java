import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private String orderID;
    private Customer customer;
    private PaymentMethod paymentMethod;
    private List <OrderItem> items;
    private LocalDateTime orderDate;
    private String shippingAddress;
    private String orderStatus;
    private double subTotal;
    private double shippingCost;
    private double totalAmount;

    public Order(String orderID, Customer customer, String shippingAddress){
        this.orderID = orderID;
        this.customer = customer;
        this.shippingAddress = shippingAddress;
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.orderStatus = "Created";
        this.subTotal = 0.0;
        this.shippingCost = 0.0;
        this.totalAmount = 0.0;
    }

    public void addItem(Product product, int quantity) {

        if (product == null) {
            System.out.println("Error: Product not found.");
            return;
        }

        if (product.isAvailable(quantity)) {
            OrderItem item = new OrderItem(product, quantity, customer);
            items.add(item);
            product.updateStock(quantity);
            calculateTotals();

            System.out.println("Added: " + quantity + " x " + product.getName() + " to order.");
        } else {
            System.out.println("Insufficient stock for " + product.getName());
        }
    }

    public void setPaymentMethod(PaymentMethod paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    public boolean processOrder(){
        if(items.isEmpty()){
            System.out.println("Cannot process empty order");
            return false;
        }
        if(paymentMethod == null){
            System.out.println("No payment method specified");
            return false;
        }
        calculateTotals();

        if(paymentMethod.processPayment(totalAmount)){
            orderStatus = " Paid ";
            customer.updatePurchaseHistory(totalAmount);
            System.out.println("Order " + orderID + " proceed successfully");
            System.out.println("Estimated Delivery : " + customer.getShippingDays() + " business days");
            return true;
        }else{
            orderStatus = " Payment Failed ";
            return false;
        }
    }

    private void calculateTotals(){
        subTotal = items.stream().mapToDouble(OrderItem :: getTotalPrice).sum();
        shippingCost = items.stream().mapToDouble(items -> items.getProduct().calculateShippingCost(shippingAddress))
                .sum() * customer.getShippingCostMultiplier();
        totalAmount = subTotal + shippingCost + (paymentMethod != null ? paymentMethod
                .getProcessingFee(subTotal) : 0);
    }

    public void displayOrderSummary() {

        System.out.println("\n================= ORDER SUMMARY =================");

        System.out.println("Order ID     : " + orderID);
        System.out.println("Customer     : " + customer.getName());
        System.out.println("Order Date   : " + orderDate);
        System.out.println("Status       : " + orderStatus);

        System.out.println("\n-------------------- Items ----------------------");

        for (OrderItem item : items) {
            System.out.printf("%-20s x%-2d  $%.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice());
        }

        System.out.println("-------------------------------------------------");
        System.out.printf("Subtotal      : $%.2f%n", subTotal);
        System.out.printf("Shipping      : $%.2f%n", shippingCost);

        if (paymentMethod != null) {
            System.out.printf("Processing Fee: $%.2f%n",
                    paymentMethod.getProcessingFee(subTotal));
        }

        System.out.println("-------------------------------------------------");
        System.out.printf("Total         : $%.2f%n", totalAmount);

        if (paymentMethod != null) {
            System.out.println("Payment Method: " + paymentMethod.getPaymentDetails());
        }

        System.out.println("=================================================");
    }

    public String getOrderID() {
        return orderID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
