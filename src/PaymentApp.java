public class PaymentApp {

    public static void main(String[] args) {

        PaymentProcessor creditCardProcessor = new CreditCardPaymentProcessor();
        creditCardProcessor.processPayment(100.0);

        PayPalService payPalService = new PayPalService();
        PaymentProcessor payPalProcessor = new PayPalAdapter(payPalService);
        payPalProcessor.processPayment(250.0);
    }
}
