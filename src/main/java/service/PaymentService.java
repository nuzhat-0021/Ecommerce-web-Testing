package service;

public class PaymentService {
    public boolean processPayment(double amount, String paymentMethod) {
        if (amount <= 0) {
            return false;
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            return false;
        }
        return true;
    }
}