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

    public double getSubtotal(){
        return this.item.getPrice() * (double)this.quantity;
    }

    public double getPrice() {

        return this.item.getPrice();
    }

    public String getDescription() {
        int var10000 = this.quantity;
        return var10000 + " x " + this.item.getDescription();
    }

    public String toString() {
        int var10000 = this.quantity;
        return "OrderItem{quantity=" + var10000 + ", item=" + this.item.getDescription() + "}";
    }
}
