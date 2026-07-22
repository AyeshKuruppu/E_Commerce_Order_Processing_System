public class RegularCustomer extends Customer{

    private int loyaltyPoints;

    public RegularCustomer(String customerID,String name,String email,String address){
        super(customerID,name,email,address);
        this.loyaltyPoints = 0;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double discountRate = 0.0;

        if(totalPurchase > 1000) discountRate = 0.55;
        else if(totalPurchase > 500) discountRate = 0.03;

        double pointDiscount = Math.min(loyaltyPoints / 100.0,originalPrice * 0.1);

        return originalPrice * (1 - discountRate) - pointDiscount;
    }

    @Override
    public int getShippingDays() {
        return 5;
    }

    @Override
    public double getShippingCostMultiplier() {
        return 1.0;
    }

    @Override
    public boolean haseReturnPrivileges() {
        return true;
    }

    public void addLoyaltyPoints(int points){
        loyaltyPoints = loyaltyPoints + points;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }
}
