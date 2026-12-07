package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;

public class VeggieHotDog extends HotDog {
    private boolean veganOnly = true;


    public VeggieHotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        super(name, basePrice, sausage, bun);
        if (!sausage.isVegan()) {
            throw new IllegalArgumentException("A veggie hot dog needs a vegan sausage.");
        }
    }

    // TODO (decorator step): accept only vegan toppings when veganOnly is true.
    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return false;
    }
}
