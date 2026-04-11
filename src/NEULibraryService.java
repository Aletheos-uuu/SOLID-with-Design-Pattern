public class NEULibraryService implements LibraryService {

    @Override
    public void borrow(Borrowable resource) {
        if (!resource.isAvailable()) {
            System.out.println("[Library] '" + resource.getTitle() + "' is currently unavailable.");
            return;
        }
        resource.borrowResource();
    }

    @Override
    public void returnResource(Borrowable resource) {
        resource.returnResource();
    }

    @Override
    public void access(Accessible resource) {
        resource.access();
    }
}