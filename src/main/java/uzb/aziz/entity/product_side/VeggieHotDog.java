package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;

public class VeggieHotDog extends HotDog{
    private boolean veganOnly=true;


    public VeggieHotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        super(name, basePrice, sausage, bun);
    }

    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return false;
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }

    @Override
    public String getDescription() {
        return "Veggie hot-dog.";
    }
}
