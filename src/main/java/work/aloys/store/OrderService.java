package work.aloys.store;

public class OrderService {
    public void placeOrder(){
        PaymentService paymentService = new StripePaymentService();
        paymentService.processPayment(10000.0);
    }
}
