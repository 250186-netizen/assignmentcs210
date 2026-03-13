package airline;

import airline.Enums.PaymentStatus;

public class CashTransaction extends Payment {
    private final double cashTendered;

    public CashTransaction(String paymentId, double amount, double cashTendered) {
        super(paymentId, amount);
        this.cashTendered = cashTendered;
    }

    @Override
    public boolean makeTransaction() {
        status = cashTendered >= amount ? PaymentStatus.COMPLETED : PaymentStatus.FAILED;
        return status == PaymentStatus.COMPLETED;
    }
}
