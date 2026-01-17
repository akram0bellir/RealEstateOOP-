public class Interaction {

    /* ---------- 1. FIELDS ---------- */
    private int interactionId;
    private int clientId;
    private int agentId;
    private String interactionType;
    private String notes;

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Interaction(int interactionId, int clientId, int agentId, String interactionType, String notes) {
        this.interactionId = interactionId;
        this.clientId = clientId;
        this.agentId = agentId;
        this.interactionType = interactionType;
        this.notes = notes;
    }

    /* ---------- 3. GETTERS & SETTERS ---------- */
    public int getInteractionId() { return interactionId; }
    public int getClientId() { return clientId; }
    public int getAgentId() { return agentId; }
    public String getInteractionType() { return interactionType; }
    public String getNotes() { return notes; }

}