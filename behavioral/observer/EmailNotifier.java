package behavioral.observer;

public class EmailNotifier implements PriceEventListener {

    String email;
    String subject;
    String body;
    Double price;

    public EmailNotifier(String email, String subject, String body, Double price) {
        this.email = email;
        this.subject = subject;
        this.body = body;
        this.price = price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void sendEmail() {
        System.out.println("Sending email to: " + email + " ,with subject: " + subject + " ,and body " + body +
                " . Price: " + price);
    }


    @Override
    public void update(double price) {
        setPrice(price);
        sendEmail();
    }
}
