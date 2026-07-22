abstract class Product {

    protected String productId;
    protected String name;
    protected double basePrice;
    protected String category;
    protected int stockQuantity;
    protected double weight;

    public Product(String productId,String name,double basePrice, String category,int stockQuantity,double weight){
        this.productId = productId;
        this.name = name;
        this.basePrice = basePrice;
        this.category = category;
        this.stockQuantity = stockQuantity;
        this.weight = weight;
    }

    public abstract double calculatePrice(int quantity, Customer customer);
    public abstract double calculateShippingCost(String destination);
    public abstract boolean requireSpecialHandling();
    public abstract String getProductDetails();

    public boolean isAvailable(int requestedQuantity){
        return stockQuantity >= requestedQuantity;
    }

    public void updateStock(int soldQuantity){
        soldQuantity -= soldQuantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getWeight() {
        return weight;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

}
