public class SmartPhone extends Electronics{

    private String operatingSystem;
    private int storageGB;
    private String cameraSpecs;
    private double screenSize;

    public SmartPhone(String productId,String name,double basePrice, String category,
                      int stockQuantity,double weight,int warrantyMonths,String brand,
                      double powerConsumptions,String operatingSystem,int storageGB,
                      String cameraSpecs,double screenSize){
        super(productId,name,basePrice,category,stockQuantity,weight,warrantyMonths,brand,powerConsumptions);
        this.operatingSystem = operatingSystem;
        this.storageGB = storageGB;
        this.cameraSpecs = cameraSpecs;
        this.screenSize = screenSize;
    }

    @Override
    public double calculatePrice(int quantity, Customer customer) {
        double unitPrice = basePrice * getWarrantyMultiplier();

        if(storageGB >= 256) unitPrice *= 1.1;
        if(cameraSpecs.contains("Pro")) unitPrice *= 1.15;
        if(screenSize > 6.5) unitPrice *= 1.05;

        double totalPrice = unitPrice * quantity;
        return customer.applyDiscount(totalPrice);
    }

    public String getProductDetails(){
        return String.format("Smartphone : %s %s \n OS : %s \n Storage : " +
                "%dGB \n Camera : %s \n Screen : %.1f\n Warranty : %d months",brand,name,
                operatingSystem,storageGB,cameraSpecs,screenSize,warrantyMonths);
    }
}
