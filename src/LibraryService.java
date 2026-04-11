public interface LibraryService {
    void borrow(Borrowable resource);
    void returnResource(Borrowable resource);
    void access(Accessible resource);
}