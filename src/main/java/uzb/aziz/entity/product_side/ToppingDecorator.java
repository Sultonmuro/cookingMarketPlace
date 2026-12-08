package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.interfaces.HotDogManufacturer;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public abstract class ToppingDecorator implements HotDogManufacturer {
    protected HotDogMenuDisplay wrapped;
    protected String name;
    protected ToppingCategory category;

    //constructor
    public ToppingDecorator(HotDogMenuDisplay wrapped, String name, ToppingCategory category) {
        this.wrapped = wrapped;
        this.name = name;
        this.category = category;
    }

    public ToppingCategory getCategory(){
        return this.category;
    }

    public String getDescription(){
        String var10000 = this.wrapped.getDescription();
        return var10000 + " + "+ this.name;
    }

    public abstract double getPrice();
}
