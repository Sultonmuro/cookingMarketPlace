package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.enums.ToppingCategory;

public class VeggieHotDog extends HotDog {
    private boolean veganOnly = true;


    public VeggieHotDog(String name, double basePrice, Sausage sausage, BunType bun,boolean veganOnly) {
        super(name, basePrice, sausage, bun);
        this.veganOnly = veganOnly;
    }

    // TODO (decorator step): accept only vegan toppings when veganOnly is true.
    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return !veganOnly || topping.getCategory() != ToppingCategory.CHEESE;
    }
}
