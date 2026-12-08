package uzb.aziz.entity.clientside;

import uzb.aziz.entity.enums.OrderStatus;
import uzb.aziz.entity.interfaces.PaymentMethod;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> itemList = new ArrayList<>();
    private double amount;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
    private String paymentMessage;

}
