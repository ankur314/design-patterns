package behavioral.strategy;

public class StandardShipping implements ShippingCalculationInterface {
    @Override
    public double calculateShippingCost(double weight) {
        return 5;
    }
}
