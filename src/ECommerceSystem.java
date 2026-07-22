import java.util.HashMap;
import java.util.Map;

public class ECommerceSystem {

    private Map<String,Product> inventory;
    private Map<String,Customer> customers;
    private Map<String,Order> orders;
    private int orderCounter;

    public ECommerceSystem(){
        this.inventory = new HashMap<>();
        this.customers = new HashMap<>();
        this.orders = new HashMap<>();
        this.orderCounter = 1;
    }

    public void addProduct(Product product){
        inventory.put(product.getProductId(), product);
        System.out.println("Added Product : " + product.getName());
    }

    public Product getProduct(String productID){
        return inventory.get(productID);
    }

    public void registerCustomer(Customer customer){
        customers.put(customer.getCustomerID(), customer);
        System.out.println("Registered Customer : " + customer.getName());
    }

    public Customer getCustomer(String customerID){
        return customers.get(customerID);
    }

    public Order createOrder(String customerID, String shippingAddress){
        Customer customer = customers.get(customerID);
        if(customer == null){
            System.out.println("Customer Not found");
            return null;
        }
        String orderID = "ORD" + String.format(" %06d ",orderCounter ++);
        Order order = new Order(orderID,customer,shippingAddress);
        orders.put(orderID,order);
        System.out.println("Created Order " + orderID + " for " + customer.getName());
        return order;
    }

    public void displayInventory() {

        System.out.println("\n========================================================");
        System.out.println("                     INVENTORY");
        System.out.println("========================================================");

        for (Product product : inventory.values()) {

            System.out.println(product.getProductDetails());

            System.out.println("--------------------------------------------------------");
            System.out.printf("%-15s : %d%n", "Stock", product.getStockQuantity());
            System.out.printf("%-15s : $%.2f%n", "Base Price", product.getBasePrice());
            System.out.println("========================================================");
        }
    }

    public void displayCustomers() {

        System.out.println("\n============================= CUSTOMERS =============================");

        System.out.printf("%-10s %-20s %-18s %-15s%n",
                "ID", "Name", "Type", "Total Purchase");

        System.out.println("--------------------------------------------------------------------");

        for (Customer customer : customers.values()) {
            System.out.printf("%-10s %-20s %-18s $%-14.2f%n",
                    customer.getCustomerID(),
                    customer.getName(),
                    customer.getClass().getSimpleName(),
                    customer.getTotalPurchase());
        }
        System.out.println("====================================================================");
    }


    public void displayOrders() {
        System.out.println("\n============================== ORDERS ==============================");

        System.out.printf("%-12s %-20s %-15s %-12s%n",
                "Order ID", "Customer", "Status", "Total");

        System.out.println("-------------------------------------------------------------------");

        for (Order order : orders.values()) {
            System.out.printf("%-12s %-20s %-15s $%-10.2f%n",
                    order.getOrderID(),
                    order.getCustomer().getName(),
                    order.getOrderStatus(),
                    order.getTotalAmount());
        }
        System.out.println("===================================================================");
    }
}
