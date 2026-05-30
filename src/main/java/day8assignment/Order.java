package day8assignment;
import java.time.LocalDateTime;

public class Order {
    String orderId;
    String customerId;
    String productId;
    int quantity;
    double orderAmount;
    LocalDateTime orderDate;
    String status;
    String paymentMode;
    String deliveryCity;
    boolean isPrime;

    public Order(String orderId, String customerId, String productId,
                 int quantity, double orderAmount, String status,
                 String paymentMode, String city, boolean isPrime) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.orderAmount = orderAmount;
        this.orderDate = LocalDateTime.now();
        this.status = status;
        this.paymentMode = paymentMode;
        this.deliveryCity = city;
        this.isPrime = isPrime;
    }
}