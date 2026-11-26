public class Main {
    public static void main(String[] args) {
        String uri = "mongodb://localhost:27017"; // your MongoDB connection string
        AdrRepository repo = new AdrRepository(uri);
        AdrService service = new AdrService(repo);
        Cli cli = new Cli(service);
        cli.start();
    }
}
