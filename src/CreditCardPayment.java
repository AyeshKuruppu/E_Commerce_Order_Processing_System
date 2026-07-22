public class CreditCardPayment extends PaymentMethod{

    private String cardNumber;
    private String cardType;
    private String expiryDate;
    private double creditLimits;

    public CreditCardPayment(String paymentID,String cardNumber,String cardType,String expiryDate,
                             double creditLimits){
        super(paymentID,0.029);
        this.cardNumber = maskCardNumber(cardNumber);
        this.cardType = cardType;
        this.expiryDate = expiryDate;
        this.creditLimits = creditLimits;
    }

    @Override
    public boolean processPayment(double amount) {
        double totalWithFee = amount + getProcessingFee(amount);
        if(totalWithFee <= creditLimits){
            System.out.println("Credit card Payment Proceeded : $ " + totalWithFee);
            return true;
        }
        System.out.println("Credit card Payment failed : Insufficient credit limit");
        return false;
    }

    @Override
    public boolean supportsRefund() {
        return false;
    }

    @Override
    public double getProcessingFee(double amount) {
        return amount * processingFee;
    }

    @Override
    public String getPaymentDetails() {
        return "Credit card : " + cardType + " ending in " + cardNumber.substring(cardNumber.length() - 4);
    }

    private String maskCardNumber(String cardNumber){
        return " **** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
