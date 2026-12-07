package uzb.aziz.entity.enums;

public enum CookingMethod {
    GRILLED("grilled"),
    BOILED("boiled"),
    FRIED("fried");

    private final String displayName;

    CookingMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
