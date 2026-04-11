public class Book implements Borrowable {
    private final String title;
    private boolean available = true;

    public Book(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "Book"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("Book '" + title + "' is unavailable.");
        available = false;
        System.out.println("[Book] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[Book] Returned: " + title);
    }
}