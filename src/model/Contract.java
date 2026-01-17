public class Contract {

    /* ---------- 1. FIELDS ---------- */
    private int contractId;
    private int transactionId; // linked to a transaction
    private String details;    // contract text or summary

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Contract(int contractId, int transactionId, String details) {
        this.contractId = contractId;
        this.transactionId = transactionId;
        this.details = details;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getContractId() { return contractId; }
    public int getTransactionId() { return transactionId; }
    public String getDetails() { return details; }

    /* ---------- 4. SETTERS ---------- */
    public void setDetails(String details) { this.details = details; }

    /* ---------- 5. UPDATE CONTRACT ---------- */
    public static boolean updateContract(Contract c, String newDetails) {
        if (newDetails != null && !newDetails.equals(c.details)) {
            c.details = newDetails;
            return true;
        }
        return false;
    }

    /* ---------- 6. toString ---------- */
    @Override
    public String toString() {
        return String.format("Contract{id=%d, transactionId=%d, details='%s'}",
                contractId, transactionId, details);
    }
}
