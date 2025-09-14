package service;

import model.Book;
import model.User;
import model.Loan;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    public LibraryService() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        loans = new ArrayList<>();
    }

    // Livros
    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public Book findBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    // Usuários
    public void addUser(User user) {
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }

    public User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    // Empréstimos
    public boolean loanBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);
        if (book != null && user != null && book.isAvailable()) {
            book.setAvailable(false);
            loans.add(new Loan(book, user));
            return true;
        }
        return false;
    }

    public boolean returnBook(int bookId) {
        Book book = findBookById(bookId);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            loans.removeIf(l -> l.getBook().getId() == bookId);
            return true;
        }
        return false;
    }

    public List<Loan> getLoans() {
        return loans;
    }
}
