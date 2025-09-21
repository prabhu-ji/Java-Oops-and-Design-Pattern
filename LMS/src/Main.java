import models.Book;
import models.Member;
import services.LibraryService;

public class Main {
    public static void main (String[] args){
        LibraryService library = new LibraryService();

        library.addBook(new Book("1984", "George Orwell"));
        library.addBook(new Book("The Hobbit", "J.R.R. Tolkien"));
        library.addBook(new Book("Clean Code", "Robert C. Martin"));
        

        Member m1 = new Member("Alice", 1);
        Member m2 = new Member("Bob", 2);


        library.issueBook("1984", m1);
        library.issueBook("The Hobbit", m1);
        library.issueBook("Clean Code", m1);
        library.issueBook("Another Book", m1);
        library.issueBook("1984", m2);


        System.out.println("\nLibrary books:");
        library.showBooks();

        library.returnBook("1984", m1);
        System.out.println("\nAfter return:");
        library.showBooks();

    }
}