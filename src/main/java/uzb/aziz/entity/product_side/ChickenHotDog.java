package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.enums.CookingMethod;

public class ChickenHotDog extends HotDog {
    private CookingMethod cookingMethod;

    public ChickenHotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        super(name, basePrice, sausage, bun);
    }

    @Override
    public String getDescription() {
        return "Chicken hot-dog.";
    }

    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return true;
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }


}
