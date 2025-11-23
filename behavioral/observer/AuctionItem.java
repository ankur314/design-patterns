package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class AuctionItem {

    double bidPrice;

    List<PriceEventListener> subscribers;

    public void subscribe(PriceEventListener priceEventListener) {
        subscribers.add(priceEventListener);
    }

    public void unsubscribe(PriceEventListener priceEventListener) {
        subscribers.remove(priceEventListener);
    }

    public double getBidPrice() {
        return bidPrice;
    }

    public AuctionItem(int bidPrice) {
        this.bidPrice = bidPrice;
        this.subscribers = new ArrayList<>();
    }

    public void setBidPrice(int bidPrice) {
        this.bidPrice = bidPrice;
        for (PriceEventListener listener : subscribers) {
            listener.update(bidPrice);
        }
    }
}
