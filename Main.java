public class Main {
    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();


        CreditCard card = new CreditCard("12005701044");
        PayPal paypal = new PayPal("aggiemerci@gmail.com");
        Bitcoin bitcoin = new Bitcoin();


        processor.processPayment(card);
        processor.processPayment(paypal);
        processor.processPayment(bitcoin);
    }
}