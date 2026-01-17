public class Client {

    /* ---------- 1. FIELDS ---------- */
    private int clientId;
    private String name;
    private String type;       // buyer, tenant, seller, landlord
    private String contact;
    private String preferences;

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Client(int clientId, String name, String type, String contact, String preferences) {
        this.clientId = clientId;
        this.name = name;
        this.type = type;
        this.contact = contact;
        this.preferences = preferences;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getClientId() { return clientId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getContact() { return contact; }
    public String getPreferences() { return preferences; }

    /* ---------- 4. SETTERS ---------- */
    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setContact(String contact) { this.contact = contact; }
    public void setPreferences(String preferences) { this.preferences = preferences; }

    /* ---------- 5. UPDATE CLIENT ---------- */
    /**
     * Updates only non-null / non-empty values
     */
    public static boolean updateClient(Client c, String newName, String newType,
                                       String newContact, String newPreferences) {
        boolean changed = false;

        if (newName != null && !newName.isEmpty() && !newName.equals(c.name)) {
            c.name = newName; changed = true;
        }
        if (newType != null && !newType.isEmpty() && !newType.equals(c.type)) {
            c.type = newType; changed = true;
        }
        if (newContact != null && !newContact.isEmpty() && !newContact.equals(c.contact)) {
            c.contact = newContact; changed = true;
        }
        if (newPreferences != null && !newPreferences.isEmpty() && !newPreferences.equals(c.preferences)) {
            c.preferences = newPreferences; changed = true;
        }
        return changed;
    }

    /* ---------- 6. CONVENIENCE HELPERS ---------- */
    public void updateDetails(String name, String type, String contact, String preferences) {
        updateClient(this, name, type, contact, preferences);
    }

    /* ---------- 7. toString ---------- */
    @Override
    public String toString() {
        return String.format("Client{id=%d, name='%s', type='%s', contact='%s', preferences='%s'}",
                             clientId, name, type, contact, preferences);
    }
}
