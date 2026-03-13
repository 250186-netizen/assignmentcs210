package airline;

public class SmsNotification extends Notification {
    public SmsNotification(String content, Customer customer) {
        super(content, customer);
    }

    @Override
    public void send() {
        System.out.println("[SMS to " + customer.phone + "] " + content);
    }
}
