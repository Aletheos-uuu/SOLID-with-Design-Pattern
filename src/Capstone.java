public class Capstone implements Borrowable {
    private final String title;
    private boolean available = true;

    public Capstone(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "Capstone"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("Capstone '" + title + "' is unavailable.");
        available = false;
        System.out.println("[Capstone] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[Capstone] Returned: " + title);
    }
}