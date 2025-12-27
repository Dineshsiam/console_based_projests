package Banking;

public class Transaction {
    private int txnId;
    private int accountId;
    private String type;
    private double amount;

    public Transaction(int accountId, String type, double amount) {
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
    }
}
