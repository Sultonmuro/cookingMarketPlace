package uzb.aziz.entity.product_side;

import uzb.aziz.entity.enums.BunType;
import uzb.aziz.entity.enums.CookingMethod;
import uzb.aziz.entity.enums.MeatKind;
import uzb.aziz.entity.enums.ProteinSource;
import uzb.aziz.entity.interfaces.HotDogManufacturer;
import uzb.aziz.entity.interfaces.HotDogMenuDisplay;

public class HotDogFactory implements HotDogManufacturer {
    @Override
    public HotDogMenuDisplay createHotDog(String choice) {
        if (choice.toLowerCase().equals("classic")) {
            Sausage classic_sausage = new MeatSausage("Meat Sausage", 12.1, 5.21, 200.42, true, "2026-12-31",
                    2, true, MeatKind.BEEF);
            HotDog classic = new ClassicHotDog("classic", 9.69, classic_sausage, BunType.WHITE);
            return classic;
        } else if (choice.toLowerCase().equals("chicken")) {
            Sausage chicken_sausage = new MeatSausage(
                    "chicken sausage", 10.92, 3.21, 50.21, true, "2026-12-31", 0, true,
                    MeatKind.CHICKEN);
            HotDog chicken_hotDog = new ChickenHotDog("Chicken hotDog", 8.89,
                    chicken_sausage, BunType.WHITE, CookingMethod.GRILLED);
            return chicken_hotDog;
        } else if (choice.toLowerCase().equals("vegan")) {
            Sausage veggie_sausage = new VeganSausage("veggie sausage",
                    9.12, 6.12, 50.21, true, "2026-12-31",
                    0, true, true, 0.54,
                    ProteinSource.SOY);
            HotDog veganHotDog = new VeggieHotDog("Vegan Hot Dog", 7.50, veggie_sausage, BunType.GLUTEN_FREE,
                    true);
            return veganHotDog;
        }
        throw new IllegalArgumentException("Unknown hot dog: " + choice);
    }
}
