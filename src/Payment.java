public class Payment {
    private int paymentId;
    private double amount;
    private PaymentStatus status;
    public Payment(int paymentId, double amount, PaymentStatus status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = status;
    }
//    public void setStatus(PaymentStatus status) {
//        this.status = status;
//    }
    public boolean makeTransaction() {
        this.status = PaymentStatus.COMPLETED;
        return true;
    }
}
class CreditCardTransaction extends Payment{
    private String nameOnCard;
    public CreditCardTransaction(int paymentId, double amount, PaymentStatus status, String nameOnCard) {
        super(paymentId, amount, status);
        this.nameOnCard = nameOnCard;
    }
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing credit card transaction for " + nameOnCard);
        return super.makeTransaction();
    }
}
class CheckTransaction extends Payment{
    private String bankName;
    private String checkNumber;
    public CheckTransaction(int paymentId, double amount, PaymentStatus status, String bankName, String checkNumber) {
        super(paymentId, amount, status);
        this.bankName = bankName;
        this.checkNumber = checkNumber;
    }
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing check transaction from bank: " + bankName + " and from number " + checkNumber);
        return super.makeTransaction();
    }
}
class CashTransaction extends Payment{
    private double cashTendered;
    public CashTransaction(int paymentId, double amount, PaymentStatus status, double cashTendered) {
        super(paymentId, amount, status);
        this.cashTendered = cashTendered;
    }
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing cash transaction: " + cashTendered);
        return super.makeTransaction();
    }
}