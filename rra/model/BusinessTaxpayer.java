package rra.model;

public class BusinessTaxpayer extends Taxpayer {

    public BusinessTaxpayer(String tin, String name, double taxableAmount) {
        super(tin, name, taxableAmount);
    }

    @Override
    public double calculateTax() {
        return getTaxableAmount() * 0.30;
    }

    @Override
    public String getTaxpayerType() {
        return "Business";
    }
}
