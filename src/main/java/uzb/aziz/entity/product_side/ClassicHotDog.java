package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;

public class ClassicHotDog extends HotDog {
    private ToppingDecorator toppingType;

    public ClassicHotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        super(name, basePrice, sausage, bun);
    }


    @Override
    public String getDescription() {
        return "Classic hot-dog.";
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }



    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return false;
    }

}
