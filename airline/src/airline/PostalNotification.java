package airline;

public class PostalNotification extends Notification {
    public PostalNotification(String content, Customer customer) {
        super(content, customer);
    }

    @Override
    public void send() {
        System.out.println("[POSTAL MAIL to " + customer.address + "] " + content);
    }
}
