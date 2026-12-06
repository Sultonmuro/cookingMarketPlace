package uzb.aziz.entity.product_side;


import uzb.aziz.entity.enums.ProteinSource;

public class VeganSausage extends Sausage{
    private boolean isVeganCertified;
    private double proteinPercent;
    private ProteinSource proteinSource;


    public VeganSausage(String name, double length, double price, double weightGrams, boolean inStock, String expireDate, int spiceLevel, boolean isHalal, boolean isVeganCertified, double proteinPercent, ProteinSource proteinSource) {
        super(name, length, price, weightGrams, inStock, expireDate, spiceLevel, isHalal);
        this.isVeganCertified = isVeganCertified;
        this.proteinPercent = proteinPercent;
        this.proteinSource = proteinSource;
    }

    public VeganSausage(boolean isVeganCertified, double proteinPercent, ProteinSource proteinSource) {
        this.isVeganCertified = isVeganCertified;
        this.proteinPercent = proteinPercent;
        this.proteinSource = proteinSource;
    }

    @Override
    public int getCookingTimeMins() {
        return 3;
    }

    @Override
    public boolean isVegan() {
        return true;
    }

    public boolean isVeganCertified() {
        return isVeganCertified;
    }

    public void setVeganCertified(boolean veganCertified) {
        isVeganCertified = veganCertified;
    }

    public double getProteinPercent() {
        return proteinPercent;
    }

    public void setProteinPercent(double proteinPercent) {
        this.proteinPercent = proteinPercent;
    }

    public ProteinSource getProteinSource() {
        return proteinSource;
    }

    public void setProteinSource(ProteinSource proteinSource) {
        this.proteinSource = proteinSource;
    }
}
