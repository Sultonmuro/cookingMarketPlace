package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public abstract class HotDog implements HotDogMenuDisplay {
        private String name;
        private double basePrice;
        private Sausage sausage;
        private BunType bun;


    public HotDog(String name, double basePrice, Sausage sausage, BunType bun) {
        this.name = name;
        this.basePrice = basePrice;
        this.sausage = sausage;
        this.bun = bun;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice + sausage.getBasePrice();
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public Sausage getSausage() {
        return sausage;
    }

    public BunType getBun() {
        return bun;
    }


    public abstract boolean acceptsTopping(ToppingDecorator topping);

    @Override
    public double getPrice() {
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        return "Hot dog default";
    }

    @Override
    public String toString() {
        return "HotDog{" +
                "name='" + name + '\'' +
                ", basePrice=" + basePrice +
                ", sausage=" + sausage +
                ", bun=" + bun +
                '}';
    }

}
