public class Shirt extends Clothing{

    private String fit;
    private boolean isLongSleeve;

    public Shirt(String productId,String name,double basePrice,int stockQuantity,double weight,
                 String size,String material,String color,String season,String fit,boolean isLongSleeve) {
        super(productId, name, basePrice, stockQuantity, weight, size, material, color, season);
        this.fit = fit;
        this.isLongSleeve = isLongSleeve;
    }

    @Override
    public double calculatePrice(int quantity, Customer customer) {
        double unitPrice = basePrice * getSeasonMultiplier();

        if(material.equalsIgnoreCase("silk")) unitPrice *= 1.5;
        else if(material.equalsIgnoreCase("wool")) unitPrice *= 1.3;

        double totalPrice = unitPrice * quantity;
        return customer.applyDiscount(totalPrice);
    }

    public String getProductDetails(){
        return String.format("Shirt : %s \n Size : %s \n Material : %s \n Color : %s \n Fit :" +
                "%s \n Sleeves : %s \n Season : %s",name,size,material,color,fit,(isLongSleeve ?
                " Long " : " Short "),season);
    }
}
