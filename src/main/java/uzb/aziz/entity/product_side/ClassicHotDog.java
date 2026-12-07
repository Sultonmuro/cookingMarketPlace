package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;

public class ClassicHotDog extends HotDog {

    public ClassicHotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        super(name, basePrice, sausage, bun);
    }

    /** A classic hot dog can take any topping. */
    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return true;
    }

}
