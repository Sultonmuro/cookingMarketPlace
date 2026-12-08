package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.ToppingCategory;
import uzb.aziz.entity.enums.VegetableType;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class JalapenoTopping extends VegetableTopping{
    private boolean pickled;
    private int slices;
    private int spiceBoost;

    //constructor

    public JalapenoTopping(HotDogMenuDisplay wrapped, String name, ToppingCategory category, VegetableType vegetableType, int portions, double pricePerPortion, boolean pickled, int slices, int spiceBoost) {
        super(wrapped, name, category, vegetableType, portions, pricePerPortion);
        this.pickled = pickled;
        this.slices = slices;
        this.spiceBoost = spiceBoost;
    }

    public String getDescription(){
        String describe = this.wrapped.getDescription();
        return describe + " + " + (this.pickled ? "pickled " : "") + "jalapeno x" + this.getPortions() + " (" + this.slices + " slices, spice +" + this.spiceBoost + ")";

    }

    public double getPrice(){
        return super.getPrice() + (double)this.slices * 0.05;
    }

    //getters and setters
    public boolean isPickled() {
        return this.pickled;
    }

    public void setPickled(boolean pickled) {
        this.pickled = pickled;
    }

    public int getSlices() {
        return slices;
    }

    public void setSlices(int slices) {
        this.slices = slices;
    }

    public int getSpiceBoost() {
        return spiceBoost;
    }

    public void setSpiceBoost(int spiceBoost) {
        this.spiceBoost = spiceBoost;
    }
}
