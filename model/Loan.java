package model;

public class Loan {
    private Book book;
    private User user;

    public Loan(Book book, User user) {
        this.book = book;
        this.user = user;
    }

    public Book getBook() { return book; }
    public User getUser() { return user; }

    @Override
    public String toString() {
        return String.format("Livro: %s | Usuário: %s", book.getTitle(), user.getName());
    }
}
