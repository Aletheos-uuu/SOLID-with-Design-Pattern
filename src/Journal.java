public class Journal implements Borrowable {
    private final String title;
    private boolean available = true;

    public Journal(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "Journal"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("Journal '" + title + "' is unavailable.");
        available = false;
        System.out.println("[Journal] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[Journal] Returned: " + title);
    }
}