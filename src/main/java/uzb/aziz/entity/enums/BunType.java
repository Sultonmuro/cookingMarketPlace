package uzb.aziz.entity.enums;

public enum BunType {
    WHITE("white"),
    WHOLE_GRAIN("whole grain"),
    BRIOCHE("brioche"),
    GLUTEN_FREE("gluten-free");

    private final String displayName;

    BunType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
