package behavioral.observer;

public class AuditLogger implements PriceEventListener {

    double price;

    public AuditLogger(double price) {
        this.price = price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void savePrice() {
        System.out.println("Price updated in DB: " + price);
    }

    @Override
    public void update(double price) {
        setPrice(price);
        savePrice();
    }
}
