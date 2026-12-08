package uzb.aziz.entity.client_side;



public class Client {
    private String name;
    private Order currentOrder;


    public Client(String name, Order currentOrder) {
        this.name = name;
        this.currentOrder = currentOrder;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public void setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
    }


    // Starts a new, empty order and makes it the current one
    public Order startOrder() {
        currentOrder = new Order();
        return currentOrder;
    }

    // Hands back the finished order and clears the current one
    public Order closeOrder() {
        Order closed = currentOrder;
        currentOrder = null;
        return closed;
    }



}
