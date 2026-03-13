package airline;

import airline.Enums.PaymentStatus;

public class CreditCardTransaction extends Payment {
    private final String nameOnCard;

    public CreditCardTransaction(String paymentId, double amount, String nameOnCard) {
        super(paymentId, amount);
        this.nameOnCard = nameOnCard;
    }

    @Override
    public boolean makeTransaction() {
        status = nameOnCard != null && !nameOnCard.isBlank() ? PaymentStatus.COMPLETED : PaymentStatus.DECLINED;
        return status == PaymentStatus.COMPLETED;
    }
}
