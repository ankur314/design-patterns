package behavioral.strategy;

public class ExpressShipping implements ShippingCalculationInterface {
    @Override
    public double calculateShippingCost(double weight) {
        return 10 + 2 * weight;
    }
}
