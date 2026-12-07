package uzb.aziz.entity.client_side;

import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class OrderItem implements HotDogMenuDisplay {
    private HotDogMenuDisplay item;
    private int quantity;

    public OrderItem(HotDogMenuDisplay item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }
    public OrderItem(){}

    public HotDogMenuDisplay getItem() {
        return item;
    }

    public void setItem(HotDogMenuDisplay item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }




    public double getSubTotal(){
        return item.getPrice() * quantity;
    }



    @Override
    public String getDescription() {
        return item.getDescription();
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "item=" + item +
                ", quantity=" + quantity +
                '}';
    }
}
