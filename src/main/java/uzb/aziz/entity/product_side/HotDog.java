package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

import java.util.Objects;

public abstract class HotDog implements HotDogMenuDisplay {
    private String name;
    private double basePrice;   // price of the hot dog itself, without the sausage
    private final Sausage sausage;
    private final BunType bun;


    public HotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative: " + basePrice);
        }
        this.name = Objects.requireNonNull(name, "name");
        this.basePrice = basePrice;
        this.sausage = Objects.requireNonNull(sausage, "sausage");
        this.bun = Objects.requireNonNull(bun, "bun");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative: " + basePrice);
        }
        this.basePrice = basePrice;
    }

    public Sausage getSausage() {
        return sausage;
    }

    public BunType getBun() {
        return bun;
    }


    public abstract boolean acceptsTopping(ToppingDecorator topping);

    /** Hot dog price plus the sausage price (which may include a meat surcharge). */
    @Override
    public double getPrice() {
        return basePrice + sausage.getPrice();
    }

    @Override
    public String getDescription() {
        return name + " with " + sausage.getName() + " in a " + bun.getDisplayName() + " bun";
    }

    @Override
    public String toString() {
        return "HotDog{" +
                "name='" + name + '\'' +
                ", basePrice=" + basePrice +
                ", sausage=" + sausage.getName() +
                ", bun=" + bun +
                '}';
    }

}
