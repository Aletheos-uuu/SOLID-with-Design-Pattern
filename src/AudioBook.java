public class AudioBook implements Borrowable {
    private final String title;
    private boolean available = true;

    public AudioBook(String title) { this.title = title; }

    @Override public String getTitle() { return title; }
    @Override public String getResourceType() { return "AudioBook"; }
    @Override public boolean isAvailable() { return available; }

    @Override
    public void borrowResource() {
        if (!available) throw new IllegalStateException("AudioBook '" + title + "' is unavailable.");
        available = false;
        System.out.println("[AudioBook] Borrowed: " + title);
    }

    @Override
    public void returnResource() {
        available = true;
        System.out.println("[AudioBook] Returned: " + title);
    }
}