import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PremiumCustomer extends Customer{

    private LocalDate membershipDate;
    private String membershipTier;

    public PremiumCustomer(String customerID,String name,String email,String address,String membershipTier){
        super(customerID,name,email,address);
        this.membershipTier = membershipTier;
        this.membershipDate = LocalDate.now();
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double discountRate;

        switch (membershipTier.toLowerCase()) {
            case "platinum":
                discountRate = 0.15;
                break;
            case "gold":
                discountRate = 0.10;
                break;
            default:
                discountRate = 0.08;
        }
        long membershipYears = ChronoUnit.YEARS.between(membershipDate,LocalDate.now());

        if(membershipYears >= 2){
            discountRate = discountRate + 0.02;

        }
        return originalPrice * (1 - discountRate);
    }

    @Override
    public int getShippingDays() {
        return membershipTier.equalsIgnoreCase("platinum") ? 1:2;
    }

    @Override
    public double getShippingCostMultiplier() {
        return 0.5;
    }

    @Override
    public boolean haseReturnPrivileges() {
        return true;
    }

    public String getMembershipTier(){
        return membershipTier;
    }
}
