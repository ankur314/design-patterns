package creational.factory;

public class SMSSender implements NotificationInterface {
    @Override
    public boolean send() {
        System.out.println("SMS is sent !!");
        return true;
    }
}
