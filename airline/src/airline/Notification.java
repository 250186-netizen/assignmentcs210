package airline;

import java.time.LocalDateTime;

public abstract class Notification {
    protected final LocalDateTime createdOn;
    protected final String content;
    protected final Customer customer;

    protected Notification(String content, Customer customer) {
        this.createdOn = LocalDateTime.now();
        this.content = content;
        this.customer = customer;
    }

    public abstract void send();
}
