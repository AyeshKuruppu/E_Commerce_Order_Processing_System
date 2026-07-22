public class ECommerceDemo {
    public static void main(String[] args) {

        ECommerceSystem eCommerceSystem = new ECommerceSystem();

        eCommerceSystem.addProduct(new Laptop("L001","Macbook Pro",2500.0,
                "Apple",10,2.0,24,"M3 Pro",70.0,
                "AMD",12,512,"14-inches"));

        eCommerceSystem.addProduct(new SmartPhone("S001","i Phone 15 Pro",120000.0,
                "Apple",15,0.2,12,"Apple",15.0,
                "IOS",256,"Pro Camera System",15.0));

        eCommerceSystem.addProduct(new Shirt("SH001","Cotton Dress Shirt",75.0,
                25,0.3,"L","Cotton","White","All Season","" +
                "Regular",true));

        eCommerceSystem.displayInventory();

        eCommerceSystem.registerCustomer(new RegularCustomer("R001","John Doe",
                "john@email.com","123 Main St"));

        eCommerceSystem.registerCustomer(new PremiumCustomer("P001","Jane Smith",
                "jane@email.com","456 Oak Ave","Platinum"));

        eCommerceSystem.registerCustomer(new BusinessCustomer("B001","Mike Johnson",
                "mike@company.com","789 Business Blvd","Tech Crop",
                "12-3456789",50000.0));

        eCommerceSystem.displayCustomers();

        System.out.println("\n ========== Creating Orders ==========");

        //Regular Customer Order
        Order order1 = eCommerceSystem.createOrder("R001","123 Main St");
        if(order1 != null){
            order1.addItem(eCommerceSystem.getProduct("SH0001"),2);
            order1.addItem(eCommerceSystem.getProduct("S001"),1);
            order1.setPaymentMethod(new CreditCardPayment("CC001","4111111111111111",
                    "Visa","12/26",50000.0));

            order1.displayOrderSummary();
            order1.processOrder();
        }

        //Premium Customer Order
        Order order2 = eCommerceSystem.createOrder("P001","456 Oak Ave");
        if(order2 != null){
            order2.addItem(eCommerceSystem.getProduct("L001"),1);
            order2.setPaymentMethod(new DigitalWalletPayment("Dw001","Paypal",
                    "jane@email.com",3000.0));
            order2.displayOrderSummary();
            order2.processOrder();
        }

        //Business Customer Order
        Order order3 = eCommerceSystem.createOrder("B001","789 Business Blvd");
        order3.addItem(eCommerceSystem.getProduct("L001"),5);
        order3.addItem(eCommerceSystem.getProduct("S001"),10);
        order3.setPaymentMethod(new BankTransferPayment("BT001","Buisness Bank",
                "1234567890","021000021"));
        order3.displayOrderSummary();
        order3.processOrder();

        System.out.println("\n =========== Final State ==========");
        eCommerceSystem.displayOrders();
        eCommerceSystem.displayCustomers();
    }
}
