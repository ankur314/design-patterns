package creational.factory;

public class PushNotificationSender implements NotificationInterface {
    @Override
    public boolean send() {
        System.out.println("Push Notification is sent !!");
        return true;
    }
}
