package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class CheeseTopping extends ToppingDecorator{
    private static final double PRICE_PER_LAYER = 0.6;
    private String cheeseType;
    private int layerNo;

    public CheeseTopping(HotDogMenuDisplay wrapped, String name, ToppingCategory category, int layerNo, String cheeseType) {
        super(wrapped, name, category);
        this.layerNo = layerNo;
        this.cheeseType = cheeseType;
    }

    public String getDescription(){
        String description = this.wrapped.getDescription();
        return description + " + " + this.cheeseType + " cheese x" + this.layerNo;

    }

    public double getPrice(){
        return this.wrapped.getPrice() + (double)this.layerNo*0.6;
    }
}
