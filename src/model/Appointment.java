public class Appointment {

    /* ---------- 1. FIELDS ---------- */
    private int appointmentId;
    private int propertyId;
    private int clientId;
    private String date;       // e.g., "2026-02-20"
    private String time;       // e.g., "14:00"
    private String status;     // Scheduled, Completed, Cancelled

    /* ---------- 2. CONSTRUCTOR ---------- */
    public Appointment(int appointmentId, int propertyId, int clientId, String date, String time, String status) {
        this.appointmentId = appointmentId;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    /* ---------- 3. GETTERS ---------- */
    public int getAppointmentId() { return appointmentId; }
    public int getPropertyId() { return propertyId; }
    public int getClientId() { return clientId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }

    /* ---------- 4. SETTERS ---------- */
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setStatus(String status) { this.status = status; }

    /* ---------- 5. UPDATE APPOINTMENT ---------- */
    public static boolean updateAppointment(Appointment a, String newDate, String newTime, String newStatus) {
        boolean changed = false;

        if (newDate != null && !newDate.isEmpty() && !newDate.equals(a.date)) {
            a.date = newDate; changed = true;
        }
        if (newTime != null && !newTime.isEmpty() && !newTime.equals(a.time)) {
            a.time = newTime; changed = true;
        }
        if (newStatus != null && !newStatus.isEmpty() && !newStatus.equals(a.status)) {
            a.status = newStatus; changed = true;
        }
        return changed;
    }

    /* ---------- 6. toString ---------- */
    @Override
    public String toString() {
        return String.format("Appointment{id=%d, propertyId=%d, clientId=%d, date='%s', time='%s', status='%s'}",
                appointmentId, propertyId, clientId, date, time, status);
    }
}
