package airline;

public class EmailNotification extends Notification {
    public EmailNotification(String content, Customer customer) {
        super(content, customer);
    }

    @Override
    public void send() {
        System.out.println("[EMAIL to " + customer.getEmail() + "] " + content);
    }
}
