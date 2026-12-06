package uzb.aziz.entity.enums;

public enum ToppingCategory {
    CHEESE(2), VEGETABLE(3), SAUCE(2);

    private final int maxPerOrder;

    ToppingCategory(int maxPerOrder) {
        this.maxPerOrder = maxPerOrder;
    }

    public int getMaxPerOrder() {
        return maxPerOrder;
    }
}
