package behavioral.strategy;

public class ShippingService {

    ShippingCalculationInterface shippingCalculationInterface;

    public ShippingService(ShippingCalculationInterface shippingCalculationInterface) {
        this.shippingCalculationInterface = shippingCalculationInterface;
    }

    public double calculateShippingCost(int weight) {
        return shippingCalculationInterface.calculateShippingCost(weight);
    }
}
