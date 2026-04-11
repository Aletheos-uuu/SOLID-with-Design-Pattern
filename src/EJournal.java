public class EJournal implements Borrowable {
    private final String title;
    private boolean available = true;

    public EJournal(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "E-Journal"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("E-Journal '" + title + "' is unavailable.");
        available = false;
        System.out.println("[E-Journal] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[E-Journal] Returned: " + title);
    }
}