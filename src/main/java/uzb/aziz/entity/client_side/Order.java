package uzb.aziz.entity.client_side;

import uzb.aziz.entity.enums.OrderStatus;
import uzb.aziz.entity.interfaces.OrderProcess;
import uzb.aziz.entity.interfaces.PaymentMethod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Order implements OrderProcess,PaymentMethod {
    private List<OrderItem> itemList = new ArrayList<>();
    private double amount;
    private OrderStatus status = OrderStatus.PENDING;
    private PaymentMethod paymentMethod;
    private String paymentMessage = "";

    public Order() {
    }


    public void addItem(OrderItem item) {
        itemList.add(item);
    }

    public boolean removeItem(int index) {
        if (index < 0 || index >= itemList.size()) return false;
        itemList.remove(index);
        return true;
    }

    public List<OrderItem> getItemList() {
        return Collections.unmodifiableList(itemList);
    }

    public boolean isEmpty() {
        return itemList.isEmpty();
    }

    // ---- money ----
    /** Sum of every item's subtotal. */
    public double getTotal() {
        double total = 0;
        for (OrderItem item : itemList) total += item.getSubTotal();
        amount = total;
        return amount;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getPaymentMessage() {
        return paymentMessage;
    }

    /** Pays the total. Success -> ACCEPTED. Failure -> false, reason in getPaymentMessage(). */
    public boolean checkOut() {
        if (itemList.isEmpty() || paymentMethod == null || status != OrderStatus.PENDING) return false;
        try {
            paymentMessage = pay(getTotal());
            status = OrderStatus.ACCEPTED;
            return true;
        } catch (IllegalArgumentException e) {
            paymentMessage = e.getMessage();
            return false;
        }
    }

    @Override
    public String pay(double amount) {
        return paymentMethod.pay(amount);
    }

    //  OrderProcess
    @Override
    public void create() {
        itemList.clear();
        amount = 0;
        paymentMethod = null;
        status = OrderStatus.PENDING;
    }

    /** Prints the order summary. */
    @Override
    public void read() {
        if (itemList.isEmpty()) {
            System.out.println("(order is empty)");
        } else {
            for (int i = 0; i < itemList.size(); i++) {
                OrderItem it = itemList.get(i);
                System.out.println(String.format(Locale.US, "%d. %s  =  $%.2f", i + 1, it.getDescription(), it.getSubTotal()));
            }
        }
        System.out.println(String.format(Locale.US, "TOTAL: $%.2f   |   Status: %s", getTotal(), status));
    }

    /** Moves the order forward: ACCEPTED -> PREPARING -> READY. */
    @Override
    public void update() {
        if (status == OrderStatus.ACCEPTED) status = OrderStatus.PREPARING;
        else if (status == OrderStatus.PREPARING) status = OrderStatus.READY;
    }

    @Override
    public void terminate() {
        create();
    }

}
