public class TestProgram {
    public static void main(String[] args) {

        Student student = new Student("Juan dela Cruz", "2024-00001", new NEULibraryService());

        sep("TEST 1: Original Resource Types");
        student.borrow(new Book("Introduction to Java Programming"));
        student.borrow(new Thesis("AI in Modern Healthcare"));
        student.borrow(new Capstone("Smart Attendance System"));
        student.borrow(new Journal("IEEE Software Engineering Journal"));
        student.borrow(new Newspaper("Manila Bulletin - April 2025"));

        sep("TEST 2: Returning a Resource");
        Book cleanCode = new Book("Clean Code");
        student.borrow(cleanCode);
        student.returnResource(cleanCode);

        sep("TEST 3: Borrowing an Unavailable Resource");
        Thesis borrowed = new Thesis("Already Borrowed Thesis");
        student.borrow(borrowed);
        student.borrow(borrowed); // should print unavailable

        sep("TEST 4: New Resource Types (OCP Proof)");
        student.borrow(new AudioBook("Clean Code by Robert C. Martin"));
        student.borrow(new EJournal("Nature Scientific Reports Vol. 14"));

        sep("TEST 5: Internet Access (ISP Proof)");
        InternetAccess station = new InternetAccess("A1");
        student.accessResource(station);
        station.release();
    }

    static void sep(String title) {
        System.out.println("\n");
        System.out.println(" " + title);
    }
}