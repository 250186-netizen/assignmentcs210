package airline;

import airline.Enums.PaymentStatus;

public class CheckTransaction extends Payment {
    private final String bankName;
    private final String checkNumber;

    public CheckTransaction(String paymentId, double amount, String bankName, String checkNumber) {
        super(paymentId, amount);
        this.bankName = bankName;
        this.checkNumber = checkNumber;
    }

    @Override
    public boolean makeTransaction() {
        status = (bankName != null && !bankName.isBlank() && checkNumber != null && !checkNumber.isBlank())
                ? PaymentStatus.SETTLED : PaymentStatus.FAILED;
        return status == PaymentStatus.SETTLED;
    }
}
