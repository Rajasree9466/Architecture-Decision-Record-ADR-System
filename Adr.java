import org.bson.types.ObjectId;

public class Adr {
    private ObjectId id;
    private String title;
    private String status;
    private String context;
    private String decision;
    private String consequences;

    public Adr(String title, String status, String context, String decision, String consequences) {
        this.title = title;
        this.status = status;
        this.context = context;
        this.decision = decision;
        this.consequences = consequences;
    }

    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }
    public String getConsequences() { return consequences; }
    public void setConsequences(String consequences) { this.consequences = consequences; }
}
