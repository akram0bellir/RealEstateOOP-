public class Transaction {

    /* ---------- 1. FIELDS ---------- */
    private int transactionId;
    private int propertyId;
    private int clientId;
    private String type; // Sale or Rent
    private double amount;
    private String deadline;

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Transaction(int transactionId, int propertyId, int clientId, String type, double amount, String deadline) {
        this.transactionId = transactionId;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.type = type;
        this.amount = amount;
        this.deadline = deadline;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getTransactionId() { return transactionId; }
    public int getPropertyId() { return propertyId; }
    public int getClientId() { return clientId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDeadline() { return deadline; }

    /* ---------- 4. SETTERS ---------- */
    public void setType(String type) { this.type = type; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDeadline(String deadline) { this.deadline = deadline; }

    /* ---------- 5. UPDATE TRANSACTION ---------- */
    public static boolean updateTransaction(Transaction t, String newType, double newAmount, String newDeadline) {
        boolean changed = false;

        if (newType != null && !newType.isEmpty() && !newType.equals(t.type)) {
            t.type = newType; changed = true;
        }
        if (newAmount >= 0 && Double.compare(t.amount, newAmount) != 0) {
            t.amount = newAmount; changed = true;
        }
        if (newDeadline != null && !newDeadline.isEmpty() && !newDeadline.equals(t.deadline)) {
            t.deadline = newDeadline; changed = true;
        }
        return changed;
    }

    /* ---------- 6. CONVENIENCE HELPER ---------- */
    public void updateDetails(String type, double amount, String deadline) {
        updateTransaction(this, type, amount, deadline);
    }

    /* ---------- 7. toString ---------- */
    @Override
    public String toString() {
        return String.format("Transaction{id=%d, propertyId=%d, clientId=%d, type='%s', amount=%.2f, deadline='%s'}",
                transactionId, propertyId, clientId, type, amount, deadline);
    }
}
