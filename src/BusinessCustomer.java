public class BusinessCustomer extends Customer{

    private String companyName;
    private String taxID;
    private double creditLimit;
    private boolean isBulkBuyer;

    public BusinessCustomer(String customerID,String name,String email,String address,
                            String companyName, String taxID, double creditLimit){
        super(customerID,name,email,address);
        this.companyName = companyName;
        this.taxID = taxID;
        this.creditLimit = creditLimit;
        this.isBulkBuyer = totalPurchase > 5000;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double discountRate = 0.12;

        if(originalPrice > 10000) discountRate += 0.05;
        if(isBulkBuyer) discountRate += 0.03;

        return originalPrice * (1 - discountRate);
    }

    @Override
    public int getShippingDays() {
        return 3;
    }

    @Override
    public double getShippingCostMultiplier() {
        return 0.7;
    }

    @Override
    public boolean haseReturnPrivileges() {
        return true;
    }

    public String getCompanyName(){
        return companyName;
    }

    public double getCreditLimit() {
        return creditLimit;
    }
}
