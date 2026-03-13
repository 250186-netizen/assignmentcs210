package airline;

import airline.Enums.PaymentStatus;

public abstract class Payment {
    protected final String paymentId;
    protected final double amount;
    protected PaymentStatus status;

    protected Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public abstract boolean makeTransaction();

    public boolean refund() {
        if (status == PaymentStatus.COMPLETED || status == PaymentStatus.SETTLED) {
            status = PaymentStatus.REFUNDED;
            return true;
        }
        return false;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public String summary() {
        return getClass().getSimpleName() + " paymentId=" + paymentId + ", amount=$" + amount + ", status=" + status;
    }
}
