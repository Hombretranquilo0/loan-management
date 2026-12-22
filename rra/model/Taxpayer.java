package rra.model;

public abstract class Taxpayer implements Taxable {

    private String tin;
    private String name;
    private double taxableAmount;

    public Taxpayer(String tin, String name, double taxableAmount) {
        if (tin == null || !tin.matches("\\d{10}"))
            throw new IllegalArgumentException("TIN must be 10 digits.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be blank.");
        if (!Double.isFinite(taxableAmount) || taxableAmount < 0)
            throw new IllegalArgumentException("Taxable amount must be a non-negative and finite number.");

        this.tin = tin;
        this.name = name;
        this.taxableAmount = taxableAmount;
    }

    public String getTin() { return tin; }
    public String getName() { return name; }
    public double getTaxableAmount() { return taxableAmount; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be blank.");
        this.name = name;
    }

    public void setTaxableAmount(double taxableAmount) {
        if (!Double.isFinite(taxableAmount) || taxableAmount < 0)
            throw new IllegalArgumentException("Taxable amount must be a non-negative finite number.");
        this.taxableAmount = taxableAmount;
    }

    public abstract String getTaxpayerType();
}
