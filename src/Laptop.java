public class Laptop extends Electronics{

    private String processor;
    private int ramGB;
    private int storageGB;
    private String screenSize;

    public Laptop(String productId,String name,double basePrice, String category,
                  int stockQuantity,double weight,int warrantyMonths,String brand,
                  double powerConsumptions,String processor,int ramGB,int storageGB,
                  String screenSize){
        super(productId,name,basePrice,category,stockQuantity,weight,warrantyMonths,
                brand,powerConsumptions);
        this.processor = processor;
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.screenSize = screenSize;
    }

    @Override
    public double calculatePrice(int quantity, Customer customer) {
        double unitPrice = basePrice * getWarrantyMultiplier();

        if(ramGB >= 16) unitPrice *= 1.2;
        if(storageGB >= 1000) unitPrice *= 1.15;

        double totalPrice = unitPrice * quantity;
        return customer.applyDiscount(totalPrice);
    }

    public String getProductDetails(){
        return String.format("Laptop : %s %s \n Processor : %s \n RAM : " +
                "%dGB \n Storage : %dGB \n Screen : %s \n Warranty : %d months", brand,name,
                processor,ramGB,storageGB,screenSize,warrantyMonths);
    }
}
