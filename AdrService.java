import org.bson.Document;
import java.util.*;

public class AdrService {
    private AdrRepository repo;

    public AdrService(AdrRepository repo) {
        this.repo = repo;
    }

    public String create(String title, String status, String context, String decision, String consequences) {
        Adr adr = new Adr(title, status, context, decision, consequences);
        return repo.save(adr);
    }

    public List<Document> list() { return repo.listAll(); }
    public Document get(String id) { return repo.findById(id); }
    public boolean update(String id, Map<String, String> updates) { return repo.update(id, updates); }
    public boolean delete(String id) { return repo.delete(id); }
    public List<Document> search(String term) { return repo.search(term); }
}
