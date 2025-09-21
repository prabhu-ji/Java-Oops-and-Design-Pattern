package services;

import java.util.ArrayList;
import java.util.List;
import models.Book;
import models.Member;

public class LibraryService{
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
    }

    public void addMember(Member member){
        members.add(member);
    }

    public void issueBook(String bookTitle, Member member){
        for (Book book : books){
            if(book.getTitle().equals(bookTitle)){
                if(book.isAvailable()){
                    if(member.canBorrow()){
                        book.borrowBook();
                        member.borrowBook(book);
                        System.out.println(bookTitle + " issued to " + member.getName());
                    } else {
                        System.out.println(member.getName() + " has already borrowed 3 books");
                    }
                } else {
                    System.out.println("Book not available...");
                }
                return;
            }
        }
        System.out.println("Book not found...");
    }

    public void returnBook(String bookTitle, Member member){
        for (Book book : member.getBorrowedBooks()){
            if(book.getTitle().equals(bookTitle) && !book.isAvailable()){
                book.returnBook();
                member.returnBook(book);
                System.out.println(member.getName() + " has returned " + bookTitle);
                return;
            }
        }
        System.out.println("Member does not have this book");
    }
    
    public void showBooks(){
        for (Book book : books){
            System.out.println(book.result());
        }
    }

}