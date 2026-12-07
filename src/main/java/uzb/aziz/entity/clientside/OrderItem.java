package uzb.aziz.entity.clientside;

import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class OrderItem {
    private int quantity;
    private HotDogMenuDisplay item;

    public OrderItem(int quantity, HotDogMenuDisplay item){
        this.quantity = quantity;
        this.item = item;
    }

    public OrderItem(){}

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public HotDogMenuDisplay getItem() {
        return item;
    }

    public void setItem(HotDogMenuDisplay item) {
        this.item = item;
    }
}
