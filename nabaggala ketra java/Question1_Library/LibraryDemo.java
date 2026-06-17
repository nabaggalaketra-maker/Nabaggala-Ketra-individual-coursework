public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("978-001", "Java Basics", "A. Smith");
        Book b2 = new Book("978-002", "Object-Oriented Programming", "B. Green");
        Book b3 = new Book("978-003", "Data Structures", "C. Brown");

        Member m1 = new Member("M001", "Alice");
        Member m2 = new Member("M002", "Brian");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("Before lending:");
        System.out.println(library);

        library.lendBook("978-001", "M001");
        library.lendBook("978-002", "M002");
        library.lendBook("978-001", "M002");

        System.out.println("After lending attempts:");
        System.out.println(library);

        library.returnBook("978-001");
        library.lendBook("978-001", "M002");

        System.out.println("After return and new loan:");
        System.out.println(library);
    }
}
