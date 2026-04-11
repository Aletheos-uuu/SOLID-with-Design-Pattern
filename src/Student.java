public class Student {
    private final String name;
    private final String studentId;
    private final LibraryService libraryService;

    public Student(String name, String studentId, LibraryService libraryService) {
        this.name = name;
        this.studentId = studentId;
        this.libraryService = libraryService;
    }

    public void borrow(Borrowable resource) {
        System.out.println("\n" + name + " borrowing: ["
                + resource.getResourceType() + "] " + resource.getTitle());
        libraryService.borrow(resource);
    }

    public void returnResource(Borrowable resource) {
        System.out.println("\n" + name + " returning: ["
                + resource.getResourceType() + "] " + resource.getTitle());
        libraryService.returnResource(resource);
    }

    public void accessResource(Accessible resource) {
        System.out.println("\n" + name + " accessing: ["
                + resource.getResourceType() + "] " + resource.getTitle());
        libraryService.access(resource);
    }

    public String getName() { return name; }
    public String getStudentId() { return studentId; }
}