import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.*;

public class AdrRepository {
    private MongoClient client;
    private MongoCollection<Document> collection;

    public AdrRepository(String uri) {
        client = MongoClients.create(uri);
        MongoDatabase db = client.getDatabase("adr_db");
        collection = db.getCollection("adrs");
        System.out.println("✅ Connected to MongoDB successfully!");
    }

    public String save(Adr adr) {
        Document doc = new Document("title", adr.getTitle())
                .append("status", adr.getStatus())
                .append("context", adr.getContext())
                .append("decision", adr.getDecision())
                .append("consequences", adr.getConsequences());
        collection.insertOne(doc);
        return doc.getObjectId("_id").toHexString();
    }

    public List<Document> listAll() {
        List<Document> docs = new ArrayList<>();
        for (Document d : collection.find()) docs.add(d);
        return docs;
    }

    public Document findById(String id) {
        return collection.find(Filters.eq("_id", new ObjectId(id))).first();
    }

    public boolean update(String id, Map<String, String> updates) {
        Document set = new Document();
        for (var e : updates.entrySet()) {
            if (e.getValue() != null && !e.getValue().isEmpty()) set.append(e.getKey(), e.getValue());
        }
        var result = collection.updateOne(Filters.eq("_id", new ObjectId(id)), new Document("$set", set));
        return result.getModifiedCount() > 0;
    }

    public boolean delete(String id) {
        var res = collection.deleteOne(Filters.eq("_id", new ObjectId(id)));
        return res.getDeletedCount() > 0;
    }

    public List<Document> search(String term) {
        List<Document> docs = new ArrayList<>();
        for (Document d : collection.find(Filters.regex("title", term, "i"))) docs.add(d);
        return docs;
    }
}
