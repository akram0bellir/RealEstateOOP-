import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Property> properties = new ArrayList<>();
    static ArrayList<Client> clients = new ArrayList<>();
    static ArrayList<Transaction> transactions = new ArrayList<>();
    static ArrayList<Contract> contracts = new ArrayList<>();
    static ArrayList<Payment> payments = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static ArrayList<Interaction> interactions = new ArrayList<>();   // NEW

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadFakeData();

        boolean running = true;
        while (running) {
            System.out.println("\n=== REAL ESTATE MANAGEMENT PANEL ===");
            System.out.println("Properties: " + properties.size() +
                               " | Clients: " + clients.size() +
                               " | Transactions: " + transactions.size() +
                               " | Contracts: " + contracts.size() +
                               " | Payments: " + payments.size() +
                               " | Appointments: " + appointments.size() +
                               " | Interactions: " + interactions.size());   // NEW

            System.out.println("1. Manage Properties");
            System.out.println("2. Manage Clients");
            System.out.println("3. Manage Transactions");
            System.out.println("4. Manage Appointments");
            System.out.println("5. View Contracts");
            System.out.println("6. View Payments");
            System.out.println("7. Manage Interactions");                   // NEW
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> propertyMenu(sc);
                case 2 -> clientMenu(sc);
                case 3 -> transactionMenu(sc);
                case 4 -> appointmentMenu(sc);
                case 5 -> listContracts();
                case 6 -> paymentMenu(sc);
                case 7 -> interactionMenu(sc);                              // NEW
                case 0 -> running = false;
                default -> System.out.println("Invalid option!");
            }
        }

        System.out.println("Exiting panel. Goodbye!");
    }

    // ----------------- FAKE DATA -----------------
    static void loadFakeData() {
        properties.add(new Property(101, "Sea View Apartment", "Apartment", 120, 150000, "Algiers", 201, 301, "Available"));
        properties.add(new Property(102, "City Center House", "House", 200, 250000, "Algiers", 202, 302, "Available"));

        clients.add(new Client(1, "John Doe", "Buyer", "555-1234", "Apartment 100-150 sqm"));
        clients.add(new Client(2, "Jane Smith", "Tenant", "555-5678", "House 180-220 sqm"));

        createTransaction(transactions, contracts, payments, properties.get(0), clients.get(0), "Sale", 155000, "2026-02-15");
        createTransaction(transactions, contracts, payments, properties.get(1), clients.get(1), "Rent", 2000, "2026-03-01");

        appointments.add(new Appointment(1, properties.get(0).getPropertyId(), clients.get(0).getClientId(), "2026-02-25", "14:00", "Scheduled"));
        appointments.add(new Appointment(2, properties.get(1).getPropertyId(), clients.get(1).getClientId(), "2026-03-05", "10:00", "Scheduled"));

        // NEW: Sample interactions
        interactions.add(new Interaction(1, 1, 201, "Call", "Discussed budget and preferred area"));
        interactions.add(new Interaction(2, 2, 202, "Email", "Sent property listings"));
    }

    // ----------------- PROPERTY MENU -----------------
    static void propertyMenu(Scanner sc) {
        System.out.println("\n--- Properties ---");
        System.out.println("1. List Properties\n2. Add Property\n3. Update Property\n4. Delete Property\n5. Search Property\n0. Back");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> properties.forEach(System.out::println);
            case 2 -> addProperty(sc);
            case 3 -> updateProperty(sc);
            case 4 -> deleteProperty(sc);
            case 5 -> searchProperty(sc);
            case 0 -> {}
            default -> System.out.println("Invalid option!");
        }
    }

    static void addProperty(Scanner sc) {
        System.out.print("Title: "); String title = sc.nextLine();
        System.out.print("Type: "); String type = sc.nextLine();
        System.out.print("Size: "); double size = sc.nextDouble();
        System.out.print("Price: "); double price = sc.nextDouble(); sc.nextLine();
        System.out.print("Location: "); String loc = sc.nextLine();
        int id = properties.size() + 101;
        properties.add(new Property(id, title, type, size, price, loc, 0, 0, "Available"));
        System.out.println("Property added!");
    }

    static void updateProperty(Scanner sc) {
        System.out.print("Enter property ID to update: "); int id = sc.nextInt(); sc.nextLine();
        Property p = properties.stream().filter(pr -> pr.getPropertyId() == id).findFirst().orElse(null);
        if (p == null) { System.out.println("Property not found!"); return; }

        System.out.print("New Title (enter to skip): "); String title = sc.nextLine();
        System.out.print("New Type (enter to skip): "); String type = sc.nextLine();
        System.out.print("New Size (-1 to skip): "); double size = sc.nextDouble();
        System.out.print("New Price (-1 to skip): "); double price = sc.nextDouble(); sc.nextLine();
        System.out.print("New Location (enter to skip): "); String loc = sc.nextLine();

        Property.updateProperty(p,
                title.isEmpty() ? null : title,
                type.isEmpty() ? null : type,
                size < 0 ? -1 : size,
                price < 0 ? -1 : price,
                loc.isEmpty() ? null : loc
        );
        System.out.println("Property updated!");
    }

    static void deleteProperty(Scanner sc) {
        System.out.print("Enter property ID to delete: "); int id = sc.nextInt(); sc.nextLine();
        properties.removeIf(p -> p.getPropertyId() == id);
        System.out.println("Property deleted!");
    }

    static void searchProperty(Scanner sc) {
        System.out.print("Enter property type to search: "); String type = sc.nextLine();
        properties.stream().filter(p -> p.getType().equalsIgnoreCase(type)).forEach(System.out::println);
    }

    // ----------------- CLIENT MENU -----------------
    static void clientMenu(Scanner sc) {
        System.out.println("\n--- Clients ---");
        System.out.println("1. List Clients\n2. Add Client\n3. Update Client\n4. Delete Client\n5. Search Client\n0. Back");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> clients.forEach(System.out::println);
            case 2 -> addClient(sc);
            case 3 -> updateClient(sc);
            case 4 -> deleteClient(sc);
            case 5 -> searchClient(sc);
            case 0 -> {}
            default -> System.out.println("Invalid option!");
        }
    }

    static void addClient(Scanner sc) {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Type (Buyer/Tenant/Seller/Landlord): "); String type = sc.nextLine();
        System.out.print("Contact: "); String contact = sc.nextLine();
        System.out.print("Preferences: "); String pref = sc.nextLine();
        int id = clients.size() + 1;
        clients.add(new Client(id, name, type, contact, pref));
        System.out.println("Client added!");
    }

    static void updateClient(Scanner sc) {
        System.out.print("Enter client ID to update: "); int id = sc.nextInt(); sc.nextLine();
        Client c = clients.stream().filter(cl -> cl.getClientId() == id).findFirst().orElse(null);
        if (c == null) { System.out.println("Client not found!"); return; }

        System.out.print("New Name (enter to skip): "); String name = sc.nextLine();
        System.out.print("New Type (enter to skip): "); String type = sc.nextLine();
        System.out.print("New Contact (enter to skip): "); String contact = sc.nextLine();
        System.out.print("New Preferences (enter to skip): "); String pref = sc.nextLine();

        Client.updateClient(c,
                name.isEmpty() ? null : name,
                type.isEmpty() ? null : type,
                contact.isEmpty() ? null : contact,
                pref.isEmpty() ? null : pref
        );
        System.out.println("Client updated!");
    }

    static void deleteClient(Scanner sc) {
        System.out.print("Enter client ID to delete: "); int id = sc.nextInt(); sc.nextLine();
        clients.removeIf(c -> c.getClientId() == id);
        System.out.println("Client deleted!");
    }

    static void searchClient(Scanner sc) {
        System.out.print("Enter client type to search: "); String type = sc.nextLine();
        clients.stream().filter(c -> c.getType().equalsIgnoreCase(type)).forEach(System.out::println);
    }

    // ----------------- TRANSACTION MENU -----------------
    static void transactionMenu(Scanner sc) {
        System.out.println("\n--- Transactions ---");
        System.out.println("1. List Transactions\n2. Create Transaction\n3. Delete Transaction\n0. Back");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> transactions.forEach(System.out::println);
            case 2 -> createTransactionInteractive(sc);
            case 3 -> deleteTransaction(sc);
            case 0 -> {}
            default -> System.out.println("Invalid option!");
        }
    }

    static void createTransactionInteractive(Scanner sc) {
        System.out.println("Select property ID: ");
        properties.forEach(p -> System.out.println(p.getPropertyId() + ": " + p.getTitle()));
        int propId = sc.nextInt(); sc.nextLine();

        System.out.println("Select client ID: ");
        clients.forEach(c -> System.out.println(c.getClientId() + ": " + c.getName()));
        int clientId = sc.nextInt(); sc.nextLine();

        System.out.print("Type (Sale/Rent): "); String type = sc.nextLine();
        System.out.print("Amount: "); double amount = sc.nextDouble(); sc.nextLine();
        System.out.print("Deadline (YYYY-MM-DD): "); String deadline = sc.nextLine();

        Property prop = properties.stream().filter(p -> p.getPropertyId() == propId).findFirst().orElse(null);
        Client client = clients.stream().filter(c -> c.getClientId() == clientId).findFirst().orElse(null);

        if (prop != null && client != null) {
            createTransaction(transactions, contracts, payments, prop, client, type, amount, deadline);
            System.out.println("Transaction created! Contract & Payment auto-generated.");
        } else {
            System.out.println("Invalid property or client ID!");
        }
    }

    static void deleteTransaction(Scanner sc) {
        System.out.print("Enter transaction ID to delete: "); int id = sc.nextInt(); sc.nextLine();
        transactions.removeIf(t -> t.getTransactionId() == id);
        contracts.removeIf(c -> c.getTransactionId() == id);
        payments.removeIf(p -> p.getTransactionId() == id);
        System.out.println("Transaction, contract & payment deleted!");
    }

    static void createTransaction(ArrayList<Transaction> transactions,
                                  ArrayList<Contract> contracts,
                                  ArrayList<Payment> payments,
                                  Property property,
                                  Client client,
                                  String type,
                                  double amount,
                                  String deadline) {
        int transactionId = transactions.size() + 1;
        Transaction t = new Transaction(transactionId, property.getPropertyId(), client.getClientId(), type, amount, deadline);
        transactions.add(t);

        String contractText = String.format("%s contract for property '%s' with client '%s', amount %.2f",
                                            type, property.getTitle(), client.getName(), amount);
        contracts.add(new Contract(contracts.size() + 1, transactionId, contractText));

        payments.add(new Payment(payments.size() + 1, transactionId, amount, deadline, "Pending"));
    }

    // ----------------- CONTRACTS -----------------
    static void listContracts() {
        System.out.println("\n--- Contracts ---");
        contracts.forEach(System.out::println);
    }

    // ----------------- PAYMENTS -----------------
    static void paymentMenu(Scanner sc) {
        System.out.println("\n--- Payments ---");
        payments.forEach(System.out::println);     
    }

    // ----------------- APPOINTMENT MENU -----------------
    static void appointmentMenu(Scanner sc) {
        System.out.println("\n--- Appointments ---");
        System.out.println("1. List Appointments\n2. Add Appointment\n3. Update Appointment\n4. Delete Appointment\n0. Back");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> appointments.forEach(System.out::println);
            case 2 -> addAppointment(sc);
            case 3 -> updateAppointment(sc);
            case 4 -> deleteAppointment(sc);
            case 0 -> {}
            default -> System.out.println("Invalid option!");
        }
    }

    static void addAppointment(Scanner sc) {
        System.out.print("Property ID: "); int pid = sc.nextInt(); sc.nextLine();
        System.out.print("Client ID: "); int cid = sc.nextInt(); sc.nextLine();
        System.out.print("Date (YYYY-MM-DD): "); String date = sc.nextLine();
        System.out.print("Time (HH:MM): "); String time = sc.nextLine();
        System.out.print("Status: "); String status = sc.nextLine();
        int id = appointments.size() + 1;
        appointments.add(new Appointment(id, pid, cid, date, time, status));
        System.out.println("Appointment added!");
    }

    static void updateAppointment(Scanner sc) {
        System.out.print("Appointment ID: "); int id = sc.nextInt(); sc.nextLine();
        Appointment a = appointments.stream().filter(ap -> ap.getAppointmentId() == id).findFirst().orElse(null);
        if (a == null) { System.out.println("Not found!"); return; }
        System.out.print("New Date (enter to skip): "); String date = sc.nextLine();
        System.out.print("New Time (enter to skip): "); String time = sc.nextLine();
        System.out.print("New Status (enter to skip): "); String status = sc.nextLine();
        Appointment.updateAppointment(a,
                date.isEmpty() ? null : date,
                time.isEmpty() ? null : time,
                status.isEmpty() ? null : status);
        System.out.println("Appointment updated!");
    }

    static void deleteAppointment(Scanner sc) {
        System.out.print("Appointment ID: "); int id = sc.nextInt(); sc.nextLine();
        appointments.removeIf(a -> a.getAppointmentId() == id);
        System.out.println("Appointment deleted!");
    }

    // ----------------- INTERACTION MENU -----------------   // NEW SECTION
    static void interactionMenu(Scanner sc) {
        System.out.println("\n--- Interactions ---");
        System.out.println("1. List Interactions\n2. Add Interaction\n3. Update Interaction\n4. Delete Interaction\n5. Search by Client ID\n0. Back");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> listInteractions();
            case 2 -> addInteraction(sc);
            case 3 -> updateInteraction(sc);
            case 4 -> deleteInteraction(sc);
            case 5 -> searchInteractionByClient(sc);
            case 0 -> {}
            default -> System.out.println("Invalid option!");
        }
    }

    static void listInteractions() {
        System.out.println("\n--- Interactions ---");
        if (interactions.isEmpty()) {
            System.out.println("No interactions found.");
        } else {
            interactions.forEach(i -> 
                System.out.printf("ID: %d | Client: %d | Agent: %d | Type: %s | Notes: %s%n",
                    i.getInteractionId(), i.getClientId(), i.getAgentId(), i.getInteractionType(), i.getNotes())
            );
        }
    }

    static void addInteraction(Scanner sc) {
        System.out.print("Client ID: "); int cid = sc.nextInt(); sc.nextLine();
        System.out.print("Agent ID: "); int aid = sc.nextInt(); sc.nextLine();
        System.out.print("Type (Call/Email/Meeting): "); String type = sc.nextLine();
        System.out.print("Notes: "); String notes = sc.nextLine();
        int id = interactions.size() + 1;
        interactions.add(new Interaction(id, cid, aid, type, notes));
        System.out.println("Interaction added!");
    }

    static void updateInteraction(Scanner sc) {
        System.out.print("Enter interaction ID to update: "); int id = sc.nextInt(); sc.nextLine();
        Interaction old = interactions.stream().filter(i -> i.getInteractionId() == id).findFirst().orElse(null);
        if (old == null) { System.out.println("Interaction not found!"); return; }

        System.out.print("New Client ID (-1 to skip): "); int cid = sc.nextInt(); sc.nextLine();
        System.out.print("New Agent ID (-1 to skip): "); int aid = sc.nextInt(); sc.nextLine();
        System.out.print("New Type (enter to skip): "); String type = sc.nextLine();
        System.out.print("New Notes (enter to skip): "); String notes = sc.nextLine();

        // Create new Interaction with same ID, preserving old values where not updated
        Interaction updated = new Interaction(
            id,
            cid < 0 ? old.getClientId() : cid,
            aid < 0 ? old.getAgentId() : aid,
            type.isEmpty() ? old.getInteractionType() : type,
            notes.isEmpty() ? old.getNotes() : notes
        );

        interactions.remove(old);
        interactions.add(updated);
        System.out.println("Interaction updated!");
    }

    static void deleteInteraction(Scanner sc) {
        System.out.print("Enter interaction ID to delete: "); int id = sc.nextInt(); sc.nextLine();
        boolean removed = interactions.removeIf(i -> i.getInteractionId() == id);
        if (removed) {
            System.out.println("Interaction deleted!");
        } else {
            System.out.println("Interaction not found!");
        }
    }

    static void searchInteractionByClient(Scanner sc) {
        System.out.print("Enter client ID to search: "); int cid = sc.nextInt(); sc.nextLine();
        var results = interactions.stream().filter(i -> i.getClientId() == cid).toList();
        if (results.isEmpty()) {
            System.out.println("No interactions found for client " + cid);
        } else {
            results.forEach(i -> 
                System.out.printf("ID: %d | Agent: %d | Type: %s | Notes: %s%n",
                    i.getInteractionId(), i.getAgentId(), i.getInteractionType(), i.getNotes())
            );
        }
    }
}