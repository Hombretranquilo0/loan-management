package rra.model;

public class IndividualTaxpayer extends Taxpayer {

    public IndividualTaxpayer(String tin, String name, double taxableAmount) {
        super(tin, name, taxableAmount);
    }

    @Override
    public double calculateTax() {
        return getTaxableAmount() * 0.15;
    }

    @Override
    public String getTaxpayerType() {
        return "Individual";
    }
}
