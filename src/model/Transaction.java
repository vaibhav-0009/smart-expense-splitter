package model;

public class Transaction {
    private int transactionId;
    private int fromUser;
    private int toUser;
    private double amount;
    private int expenseId;

    public Transaction() {}

    public Transaction(int fromUser, int toUser, double amount, int expenseId) {
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.amount = amount;
        this.expenseId = expenseId;
    }

    // getters and setters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
    public int getFromUser() { return fromUser; }
    public void setFromUser(int fromUser) { this.fromUser = fromUser; }
    public int getToUser() { return toUser; }
    public void setToUser(int toUser) { this.toUser = toUser; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public int getExpenseId() { return expenseId; }
    public void setExpenseId(int expenseId) { this.expenseId = expenseId; }
}
