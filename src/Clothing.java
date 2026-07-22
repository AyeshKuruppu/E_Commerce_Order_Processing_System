abstract class Clothing extends Product{

    protected String size;
    protected String material;
    protected String color;
    protected String season;

    public Clothing(String productId,String name,double basePrice,int stockQuantity,double weight,
                    String size,String material,String color,String season){
        super(productId,name,basePrice,"Clothing",stockQuantity,weight);
        this.size = size;
        this.material = material;
        this.color = color;
        this.season = season;
    }

    @Override
    public double calculateShippingCost(String destination) {
        return weight * 1.5;
    }

    @Override
    public boolean requireSpecialHandling() {
        return material.equalsIgnoreCase("silk") || material.equalsIgnoreCase("wool");
    }

    protected double getSeasonMultiplier(){
        String currentSeason  = getCurrentSeason();
        return season.equalsIgnoreCase(currentSeason) ? 1.1 : 0.9;
    }

    private String getCurrentSeason(){
        return "Winter";
    }
}
