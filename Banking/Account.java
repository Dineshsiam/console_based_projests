package Banking;

public class Account {
    private int accountId;
    private int userId;
    private double balance;
    private String status;

    public Account(int accountId, int userId, double balance, String status) {
        this.accountId = accountId;
        this.userId = userId;
        this.balance = balance;
        this.status = status;
    }

    public int getAccountId() { return accountId; }
    public double getBalance() { return balance; }
    public String getStatus() { return status; }
    public void addBalance(double nBalance) {  balance+=nBalance; }
    public void removeBalance(double nBalance) {  balance-=nBalance; }
}
