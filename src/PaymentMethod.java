abstract class PaymentMethod {

    protected String paymentID;
    protected double processingFee;

    public PaymentMethod(String paymentID,double processingFee){
        this.paymentID = paymentID;
        this.processingFee = processingFee;
    }

    public abstract boolean processPayment(double amount);
    public abstract boolean supportsRefund();
    public abstract double getProcessingFee(double amount);
    public abstract String getPaymentDetails();

}
