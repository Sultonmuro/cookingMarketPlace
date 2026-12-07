package uzb.aziz.entity.product_side;

public abstract class Sausage {
    private String name;
    private double length;
    private double basePrice;
    private double weightGrams;
    private boolean inStock;
    private String expireDate;
    private int spiceLevel;
    private boolean isHalal;


    public Sausage(String name, double length, double basePrice, double weightGrams, boolean inStock, String expireDate, int spiceLevel, boolean isHalal) {
        this.name = name;
        this.length = length;
        this.basePrice = basePrice;
        this.weightGrams = weightGrams;
        this.inStock = inStock;
        this.expireDate = expireDate;
        this.spiceLevel = spiceLevel;
        this.isHalal = isHalal;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    /** Price the customer pays for this sausage; subclasses may add surcharges. */
    public double getPrice() {
        return basePrice;
    }

    public double getWeightGrams() {
        return weightGrams;
    }

    public void setWeightGrams(double weightGrams) {
        this.weightGrams = weightGrams;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public String getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }

    public int getSpiceLevel() {
        return spiceLevel;
    }

    public void setSpiceLevel(int spiceLevel) {
        this.spiceLevel = spiceLevel;
    }

    public boolean isHalal() {
        return isHalal;
    }

    public void setHalal(boolean halal) {
        isHalal = halal;
    }

    public abstract int getCookingTimeMins();
    public abstract boolean isVegan();

}
