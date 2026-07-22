abstract class Electronics extends Product{

    protected int warrantyMonths;
    protected String brand;
    protected double powerConsumptions;

    public Electronics(String productId,String name,double basePrice, String category,
                       int stockQuantity,double weight,int warrantyMonths,String brand,
                       double powerConsumptions){
        super(productId,name,basePrice,category,stockQuantity,weight);
        this.brand = brand;
        this.powerConsumptions = powerConsumptions;
    }

    @Override
    public double calculateShippingCost(String destination) {
        double baseCost = weight * 2.5;
        double packingCost = 5.0;
        return baseCost + packingCost;
    }

    @Override
    public boolean requireSpecialHandling() {
        return true;
    }

    public double getWarrantyMultiplier(){
        return 1.0 + (warrantyMonths * 0.01);
    }
}
