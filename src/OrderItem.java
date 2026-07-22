public class OrderItem {

    private Product product;
    private int quantity;
    private double unitPrice;
    private double totalPrice;

    public OrderItem(Product product,int quantity,Customer customer){
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = product.calculatePrice(1,customer);
        this.totalPrice = product.calculatePrice(quantity,customer);
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
}
