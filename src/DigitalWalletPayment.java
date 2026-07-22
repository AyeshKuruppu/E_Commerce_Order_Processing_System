public class DigitalWalletPayment extends PaymentMethod{

    private String walletProvider;
    private String accountEmail;
    private double walletBalance;

    public DigitalWalletPayment(String paymentID,String walletProvider,String accountEmail,
                                double walletBalance){
        super(paymentID,0.015);
        this.walletProvider = walletProvider;
        this.accountEmail = accountEmail;
        this.walletBalance = walletBalance;
    }

    @Override
    public boolean processPayment(double amount) {
        double totalWithFee = amount + getProcessingFee(amount);
        if(totalWithFee <= walletBalance){
            walletBalance -= totalWithFee;
            System.out.println("Digital Wallet Payment Proceeded : $ " + totalWithFee);
            return true;
        }
        System.out.println(" Digital Wallet Payment failed : Insufficient balance");
        return false;
    }

    @Override
    public boolean supportsRefund() {
        return true;
    }

    @Override
    public double getProcessingFee(double amount) {
        return amount * processingFee;
    }

    @Override
    public String getPaymentDetails() {
        return "Digital Wallet : " + walletProvider + " ( " + accountEmail + " ) ";
    }
}
