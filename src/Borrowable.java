public interface Borrowable extends LibraryResource {
    boolean isAvailable();
    void borrowResource();
    void returnResource();
}