package models;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private int id;
    private List<Book> borrowedBooks = new ArrayList<>();
    
    public Member(String name, int id){
        this.name = name;
        this.id = id;
    }
    
    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }

    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }
    
    public boolean canBorrow(){
        return borrowedBooks.size() < 3;
    }

    public void borrowBook(Book book){
        borrowedBooks.add(book);
    }

    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

    public String result(){
        return name + " (ID " + id + ")";
    }
}
