public class Thesis implements Borrowable {
    private final String title;
    private boolean available = true;

    public Thesis(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "Thesis"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("Thesis '" + title + "' is unavailable.");
        available = false;
        System.out.println("[Thesis] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[Thesis] Returned: " + title);
    }
}