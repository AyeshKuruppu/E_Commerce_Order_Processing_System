public class BankTransferPayment extends PaymentMethod{

    private String bankName;
    private String accountNumber;
    private String routingNumber;

    public BankTransferPayment(String paymentID,String bankName,String accountNumber,
                               String routingNumber){
        super(paymentID,0.005);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.routingNumber = routingNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        double totalWithFee = amount + getProcessingFee(amount);

        System.out.println("Bank Transfer payment Proceed : $ " + totalWithFee);
        System.out.println("Noted : Bank Transfer may take 2-3 business days to complete");

        return true;
    }

    @Override
    public boolean supportsRefund() {
        return false;
    }

    @Override
    public double getProcessingFee(double amount) {
        return Math.max(amount * processingFee, 1.0);
    }

    @Override
    public String getPaymentDetails() {
        return "Bank Transfer : " + bankName + " account ending in " + accountNumber.substring(accountNumber.length() - 4);
    }

    private String maskAccountNumber(String accountNumber){
        return " **** "  + accountNumber.substring(accountNumber.length() - 4);
    }
}
