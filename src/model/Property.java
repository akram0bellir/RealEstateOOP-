import java.util.Objects;

public class Property {

    /* ---------- 1. FIELDS ---------- */
    private int propertyId;
    private String title;
    private String type;
    private double size;
    private double price;
    private String location;
    private int ownerId;
    private int agentId;
    private String status;

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Property(int propertyId, String title, String type, double size, double price,
                    String location, int ownerId, int agentId, String status) {
        this.propertyId = propertyId;
        this.title = title;
        this.type = type;
        this.size = size;
        this.price = price;
        this.location = location;
        this.ownerId = ownerId;
        this.agentId = agentId;
        this.status = status;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getPropertyId() { return propertyId; }
    public String getTitle()    { return title; }
    public String getType()     { return type; }
    public double getSize()     { return size; }
    public double getPrice()    { return price; }
    public String getLocation() { return location; }
    public int getOwnerId()     { return ownerId; }
    public int getAgentId()     { return agentId; }
    public String getStatus()   { return status; }

    /* ---------- 4. SETTERS (kept for legacy use) ---------- */
    public void setTitle(String title)       { this.title = title; }
    public void setType(String type)         { this.type = type; }
    public void setSize(double size)         { this.size = size; }
    public void setPrice(double price)       { this.price = price; }
    public void setLocation(String location) { this.location = location; }
    public void setStatus(String status)     { this.status = status; }

    /* ---------- 5. WIRE-READY UPDATE ---------- */
    /**
     * Update only the supplied, non-null / non-negative values.
     * Strings : null = skip,  ""  = wipe.
     * doubles : negative value = skip.
     * ints    : negative value = skip.
     */
    public static boolean updateProperty(Property p,
                                         String  newTitle,
                                         String  newType,
                                         double  newSize,
                                         double  newPrice,
                                         String  newLocation,
                                         int     newAgentId,
                                         String  newStatus) {

        boolean changed = false;

        if (newTitle != null && !Objects.equals(p.title, newTitle)) {
            p.title = newTitle; changed = true;
        }
        if (newType != null && !Objects.equals(p.type, newType)) {
            p.type = newType; changed = true;
        }
        if (newSize >= 0 && Double.compare(p.size, newSize) != 0) {
            p.size = newSize; changed = true;
        }
        if (newPrice >= 0 && Double.compare(p.price, newPrice) != 0) {
            p.price = newPrice; changed = true;
        }
        if (newLocation != null && !Objects.equals(p.location, newLocation)) {
            p.location = newLocation; changed = true;
        }
        if (newAgentId >= 0 && p.agentId != newAgentId) {
            p.agentId = newAgentId; changed = true;
        }
        if (newStatus != null && !Objects.equals(p.status, newStatus)) {
            p.status = newStatus; changed = true;
        }
        return changed;
    }

    /* ---------- 6. CONVENIENCE OVERLOADS ---------- */
    public static boolean updateProperty(Property p, String newTitle, String newType,
                                         double newSize, double newPrice, String newLocation) {
        return updateProperty(p, newTitle, newType, newSize, newPrice, newLocation, -1, null);
    }
    public static boolean updateProperty(Property p, String newTitle, String newType) {
        return updateProperty(p, newTitle, newType, -1, -1, null, -1, null);
    }
    public static boolean updateProperty(Property p) {
        return updateProperty(p, null, null, -1, -1, null, -1, null);
    }

    /* ---------- 7. LEGACY HELPERS (unchanged behaviour) ---------- */
    public void updateDetails(String title, String type, double size, double price, String location) {
        updateProperty(this, title, type, size, price, location);
    }
    public void changeStatus(String status) {
        updateProperty(this, null, null, -1, -1, null, -1, status);
    }
    public void assignAgent(int agentId) {
        updateProperty(this, null, null, -1, -1, null, agentId, null);
    }

    /* ---------- 8. toString ---------- */
    @Override
    public String toString() {
        return String.format("Property{id=%d, title='%s', type='%s', size=%.2f, price=%.2f, " +
                             "location='%s', ownerId=%d, agentId=%d, status='%s'}",
                             propertyId, title, type, size, price,
                             location, ownerId, agentId, status);
    }
}