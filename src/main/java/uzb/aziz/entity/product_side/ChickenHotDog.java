package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.enums.CookingMethod;

import java.util.Objects;

public class ChickenHotDog extends HotDog {
    private CookingMethod cookingMethod = CookingMethod.GRILLED;

    public ChickenHotDog(String name, double basePrice, Sausage sausage, BunType bun,CookingMethod cookingMethod) {
        super(name, basePrice, sausage, bun);
        this.cookingMethod = cookingMethod;
    }

    public CookingMethod getCookingMethod() {
        return cookingMethod;
    }

    public void setCookingMethod(CookingMethod cookingMethod) {
        this.cookingMethod = Objects.requireNonNull(cookingMethod, "cookingMethod");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (" + cookingMethod.getDisplayName() + ")";
    }

    @Override
    public boolean acceptsTopping(ToppingDecorator topping) {
        return true;
    }

}
