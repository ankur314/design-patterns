package creational.factory;

public class EmailSender implements NotificationInterface {
    @Override
    public boolean send() {
        System.out.println("Email is sent !!");
        return true;
    }
}
