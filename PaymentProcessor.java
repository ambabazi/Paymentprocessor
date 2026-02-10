public class PaymentProcessor {


    public void processPayment(CreditCard creditCard) {
        System.out.println("Processing Credit Card Payment for card: " + creditCard.getCardNumber());
    }


    public void processPayment(PayPal payPal) {
        System.out.println("Processing PayPal Payment for account: " + payPal.getEmail());
    }

    // New overloaded method for Bitcoin
    public void processPayment(Bitcoin bitcoin) {
        System.out.println("Processing Bitcoin Payment with Transaction ID: " + bitcoin.getTransactionId());
    }
}