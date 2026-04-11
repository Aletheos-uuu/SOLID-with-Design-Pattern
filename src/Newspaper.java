public class Newspaper implements Borrowable {
    private final String title;
    private boolean available = true;

    public Newspaper(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "Newspaper"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("Newspaper '" + title + "' is unavailable.");
        available = false;
        System.out.println("[Newspaper] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[Newspaper] Returned: " + title);
    }
}