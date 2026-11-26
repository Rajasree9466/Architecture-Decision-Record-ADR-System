import org.bson.Document;
import java.util.*;

public class Cli {
    private AdrService service;
    private Scanner scanner = new Scanner(System.in);

    public Cli(AdrService service) {
        this.service = service;
    }

    public void start() {
        System.out.println("=== ADR Console System ===");
        System.out.println("Connected to database.");
        System.out.println("Type 'help' for commands.");

        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split(" ", 2);
            String cmd = parts[0].toLowerCase();
            String arg = parts.length > 1 ? parts[1] : null;

            switch (cmd) {
                case "help": help(); break;
                case "create": create(); break;
                case "list": list(); break;
                case "view": view(arg); break;
                case "update": update(arg); break;
                case "delete": delete(arg); break;
                case "search": search(arg); break;
                case "exit": System.out.println("Goodbye!"); return;
                default: System.out.println("Unknown command. Type 'help'.");
            }
        }
    }

    private void help() {
        System.out.println("Commands:");
        System.out.println(" create - add a new ADR");
        System.out.println(" list - list all ADRs");
        System.out.println(" view <id> - show ADR details");
        System.out.println(" update <id> - update an ADR");
        System.out.println(" delete <id> - remove an ADR");
        System.out.println(" search <term> - search ADR titles");
        System.out.println(" exit - quit program");
    }

    private void create() {
        System.out.print("Title: "); String title = scanner.nextLine();
        System.out.print("Status: "); String status = scanner.nextLine();
        System.out.print("Context: "); String context = scanner.nextLine();
        System.out.print("Decision: "); String decision = scanner.nextLine();
        System.out.print("Consequences: "); String consequences = scanner.nextLine();

        String id = service.create(title, status, context, decision, consequences);
        System.out.println("✅ Created ADR with ID: " + id);
    }

    private void list() {
        List<Document> docs = service.list();
        if (docs.isEmpty()) { System.out.println("No ADRs found."); return; }
        for (Document d : docs) {
            System.out.println(d.getObjectId("_id") + " | " + d.getString("title") + " | " + d.getString("status"));
        }
    }

    private void view(String id) {
        if (id == null) { System.out.println("Usage: view <id>"); return; }
        Document d = service.get(id);
        if (d == null) { System.out.println("Not found."); return; }
        System.out.println("Title: " + d.getString("title"));
        System.out.println("Status: " + d.getString("status"));
        System.out.println("Context: " + d.getString("context"));
        System.out.println("Decision: " + d.getString("decision"));
        System.out.println("Consequences: " + d.getString("consequences"));
    }

    private void update(String id) {
        if (id == null) { System.out.println("Usage: update <id>"); return; }
        Map<String, String> updates = new HashMap<>();
        System.out.print("New title: "); updates.put("title", scanner.nextLine());
        System.out.print("New status: "); updates.put("status", scanner.nextLine());
        System.out.print("New context: "); updates.put("context", scanner.nextLine());
        System.out.print("New decision: "); updates.put("decision", scanner.nextLine());
        System.out.print("New consequences: "); updates.put("consequences", scanner.nextLine());
        boolean ok = service.update(id, updates);
        System.out.println(ok ? "Updated successfully." : "Update failed.");
    }

    private void delete(String id) {
        if (id == null) { System.out.println("Usage: delete <id>"); return; }
        boolean ok = service.delete(id);
        System.out.println(ok ? "Deleted." : "Delete failed.");
    }

    private void search(String term) {
        if (term == null) { System.out.println("Usage: search <term>"); return; }
        List<Document> results = service.search(term);
        for (Document d : results) System.out.println(d.getObjectId("_id") + " | " + d.getString("title"));
    }
}
