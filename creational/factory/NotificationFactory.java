package creational.factory;

public class NotificationFactory {

    NotificationInterface notificationInterface;

    public NotificationFactory(Channels channels) {
        switch (channels) {
            case EMAIL:
                notificationInterface = new EmailSender();
                break;
            case PUSH_NOTIFICATION:
                notificationInterface = new PushNotificationSender();
                break;
            case SMS:
                notificationInterface = new SMSSender();
                break;
            default:
                break;
        }
    }

    public boolean send() {
        return notificationInterface.send();
    }
}
