package behavioral.strategy;

public class FreeShipping implements ShippingCalculationInterface{
    @Override
    public double calculateShippingCost(double weight) {
        return 0;
    }
}
