package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.MeatKind;

public class MeatSausage extends Sausage{
    private MeatKind meatKind;


    public MeatSausage(String name, double length, double price, double weightGrams, boolean inStock, String expireDate, int spiceLevel, boolean isHalal, MeatKind meatKind) {
        super(name, length, price, weightGrams, inStock, expireDate, spiceLevel, isHalal);
        this.meatKind = meatKind;
    }
    public MeatSausage(){};

    @Override
    public int getCookingTimeMins() {
        return 5;
    }

    public MeatKind getMeatKind() {
        return meatKind;
    }

    public void setMeatKind(MeatKind meatKind) {
        this.meatKind = meatKind;
    }

    @Override
    public boolean isVegan() {
        return false;
    }

    private void addFee(MeatSausage sausage){
        sausage = new MeatSausage();

        if(MeatKind.BEEF==sausage.getMeatKind()){
            System.out.print("Price updated, the base Price goes from " + sausage.getBasePrice());
            sausage.setBasePrice(sausage.getBasePrice() + 2.25);
            System.out.print(" to " + sausage.getBasePrice());
        } else if (MeatKind.LAMB==sausage.getMeatKind()) {
            sausage.setBasePrice(sausage.getBasePrice() + 2.95);
        } else if(MeatKind.CHICKEN==sausage.getMeatKind() || MeatKind.TURKEY==sausage.getMeatKind()){
            sausage.setBasePrice(sausage.getBasePrice() + 1.99);
        }
        System.out.println("Everything remains the same(MeatSausage.class method addFee)");
    }
}
