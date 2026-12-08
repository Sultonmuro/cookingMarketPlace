package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class SauceTopping extends ToppingDecorator{
    private String sauceName;
    private double amount;
    private int spiceLevel;

    //constructors
    public SauceTopping(HotDogMenuDisplay wrapped, String name, ToppingCategory category) {
        super(wrapped, name, category);
    }

    public SauceTopping(HotDogMenuDisplay wrapped, String name, ToppingCategory category, String sauceName, double amount, int spiceLevel) {
        super(wrapped, name, category);
        this.sauceName = sauceName;
        this.amount = amount;
        this.spiceLevel = spiceLevel;
    }

    public String getDescription(){
        String describe = this.wrapped.getDescription();
        return describe + " + " + this.sauceName + " sauce (" + (int)this.amount + "ml, spice " + this.spiceLevel + ")";
    }

    public double getPrice() {
        return this.wrapped.getPrice() + this.amount * 0.02;
    }

    //getters and setters

    public String getSauceName() {
        return sauceName;
    }

    public void setSauceName(String sauceName) {
        this.sauceName = sauceName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getSpiceLevel() {
        return spiceLevel;
    }

    public void setSpiceLevel(int spiceLevel) {
        this.spiceLevel = spiceLevel;
    }
}
