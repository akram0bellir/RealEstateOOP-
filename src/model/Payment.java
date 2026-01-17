public class Payment {

    /* ---------- 1. FIELDS ---------- */
    private int paymentId;
    private int transactionId; // linked to a transaction
    private double amount;
    private String date;
    private String status; // pending, completed, late

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Payment(int paymentId, int transactionId, double amount, String date, String status) {
        this.paymentId = paymentId;
        this.transactionId = transactionId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getPaymentId() { return paymentId; }
    public int getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getStatus() { return status; }

    /* ---------- 4. SETTERS ---------- */
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(String date) { this.date = date; }
    public void setStatus(String status) { this.status = status; }

    /* ---------- 5. UPDATE PAYMENT ---------- */
    public static boolean updatePayment(Payment p, double newAmount, String newDate, String newStatus) {
        boolean changed = false;
        if (newAmount >= 0 && Double.compare(p.amount, newAmount) != 0) {
            p.amount = newAmount; changed = true;
        }
        if (newDate != null && !newDate.isEmpty() && !newDate.equals(p.date)) {
            p.date = newDate; changed = true;
        }
        if (newStatus != null && !newStatus.isEmpty() && !newStatus.equals(p.status)) {
            p.status = newStatus; changed = true;
        }
        return changed;
    }

    /* ---------- 6. toString ---------- */
    @Override
    public String toString() {
        return String.format("Payment{id=%d, transactionId=%d, amount=%.2f, date='%s', status='%s'}",
                paymentId, transactionId, amount, date, status);
    }
}
