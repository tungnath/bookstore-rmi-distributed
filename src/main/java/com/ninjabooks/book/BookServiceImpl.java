package com.ninjabooks.book;

import com.ninjabooks.common.RemoteBookException;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Implementation of Book Service. Server side implementation of remote interface (BookService)
 */
public class BookServiceImpl extends UnicastRemoteObject implements BookService {

    private static final Logger LOGGER = Logger.getLogger(BookServiceImpl.class.getName());
    private final Map<String, Book> bookDatabase = new HashMap<>();

    public BookServiceImpl() throws RemoteException {
        super();

        // mocking books
        bookDatabase.put("978-0133859034", new Book("SOA with Java", "Thomas Erl"));
        bookDatabase.put("978-0201633610", new Book("Design Patterns", "Erich Gamma et al."));
        bookDatabase.put("978-0321125217", new Book("Java SOA Cookbook: SOA Implementation Recipes, Tips, and Techniques", "Eben Hewitt"));

        LOGGER.info("BookServiceImpl initialized with " + bookDatabase.size() + " books.");

    }

    @Override
    public String getBookTitle(String isbn) throws RemoteBookException {

        LOGGER.info("Received getBookTitle request for ISBN: " + isbn);
        Book book = bookDatabase.get(isbn);

        if (book == null) {
            String errorMsg = "Book not found for ISBN: " + isbn;
            LOGGER.warning(errorMsg);

            throw new RemoteBookException(errorMsg);
        }

        return book.getTitle();

    }

    @Override
    public String getAuthor(String isbn) throws RemoteBookException {
        LOGGER.info("Received getAuthor request for ISBN: " + isbn);
        Book book = bookDatabase.get(isbn);

        if (book == null) {
            String errorMsg = "Book not found for ISBN: " + isbn;
            LOGGER.warning(errorMsg);

            throw new RemoteBookException(errorMsg);
        }

        return book.getAuthor();
    }

    @Override
    public boolean addBook(String isbn, String title, String author) throws RemoteBookException {
        LOGGER.info("Received addBook request for ISBN: " + isbn + ", Title: " + title);

        if (bookDatabase.containsKey(isbn)) {
            String errorMsg = "Book with ISBN " + isbn + " already exists.";
            LOGGER.warning(errorMsg);
            throw new RemoteBookException(errorMsg);
        }

        bookDatabase.put(isbn, new Book(title, author));
        LOGGER.info("Added new book: " + title);

        return true;
    }

    private static class Book {
        private final String title;
        private final String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }
    }

}