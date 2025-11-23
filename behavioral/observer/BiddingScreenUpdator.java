package behavioral.observer;

public class BiddingScreenUpdator implements PriceEventListener {

    double price;

    public BiddingScreenUpdator(double price) {
        this.price = price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void render() {
        System.out.println("Price rendered on the screen: " + price);
    }

    @Override
    public void update(double price) {
        setPrice(price);
        render();
    }
}
