package uzb.aziz.entity.enums;

public enum MeatKind {
    BEEF(2.25),
    CHICKEN(1.99),
    TURKEY(1.99),
    LAMB(2.95);

    private final double surcharge;

    MeatKind(double surcharge) {
        this.surcharge = surcharge;
    }

    /** Extra cost added to a sausage made from this meat. */
    public double getSurcharge() {
        return surcharge;
    }
}
