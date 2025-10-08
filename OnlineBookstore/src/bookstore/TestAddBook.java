package bookstore;

import bookstore.dao.BookDAO;
import bookstore.models.Book;

public class TestAddBook {
    public static void main(String[] args) {
        BookDAO dao = new BookDAO();
        Book b = new Book(0, "Test Driven Development", "Kent Beck", 399.99);
        boolean ok = dao.addBook(b);
        System.out.println("addBook returned: " + ok);
        System.out.println("All books after insert:");
        dao.getAllBooks().forEach(book -> System.out
                .println(book.getId() + ": " + book.getTitle() + " - " + book.getAuthor() + " - " + book.getPrice()));
    }
}
