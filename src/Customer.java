abstract class Customer {

    protected String customerID;
    protected String name;
    protected String email;
    protected String address;
    protected double totalPurchase;

    public Customer(String customerID,String name,String email,String address){
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.address = address;
        this.totalPurchase = 0.0;
    }

    public abstract double applyDiscount(double originalPrice);
    public abstract int getShippingDays();
    public abstract double getShippingCostMultiplier();
    public abstract boolean haseReturnPrivileges();

    public void updatePurchaseHistory(double amount){
        totalPurchase = totalPurchase + amount;
    }

    public String getCustomerID(){
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public double getTotalPurchase(){
        return totalPurchase;
    }
}
