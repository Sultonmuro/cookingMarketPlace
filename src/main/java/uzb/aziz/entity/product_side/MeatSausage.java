package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.MeatKind;

import java.util.Objects;

public class MeatSausage extends Sausage {
    private MeatKind meatKind;


    public MeatSausage(String name, double length, double price, double weightGrams, boolean inStock, String expireDate, int spiceLevel, boolean isHalal, MeatKind meatKind) {
        super(name, length, price, weightGrams, inStock, expireDate, spiceLevel, isHalal);
        this.meatKind = Objects.requireNonNull(meatKind, "meatKind");
    }

    @Override
    public int getCookingTimeMins() {
        return 5;
    }

    public MeatKind getMeatKind() {
        return meatKind;
    }

    public void setMeatKind(MeatKind meatKind) {
        this.meatKind = Objects.requireNonNull(meatKind, "meatKind");
    }

    @Override
    public boolean isVegan() {
        return false;
    }

    /** Base price plus the surcharge for the kind of meat (replaces the old addFee method). */
    @Override
    public double getPrice() {
        return super.getPrice() + meatKind.getSurcharge();
    }
}
