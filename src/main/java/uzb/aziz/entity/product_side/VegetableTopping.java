package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.enums.VegetableType;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class VegetableTopping extends ToppingDecorator{
    private VegetableType vegetableType;
    private int portions;
    private double pricePerPortion;

    //constructor
    public VegetableTopping(HotDogMenuDisplay wrapped, String name, ToppingCategory category, VegetableType vegetableType, int portions, double pricePerPortion) {
        super(wrapped, name, category);
        this.vegetableType = vegetableType;
        this.portions = portions;
        this.pricePerPortion = pricePerPortion;
    }

    public int getPortions(){
        return this.portions;
    }

    public VegetableType getVegetableType(){
        return this.vegetableType;
    }

    public String getDescription(){
        String var10000 = this.wrapped.getDescription();
        return var10000 + " + " + this.vegetableType.name().toLowerCase() + " x" + this.portions;
    }

    public double getPrice(){
        return this.wrapped.getPrice() + (double)this.portions*this.pricePerPortion;
    }
}
