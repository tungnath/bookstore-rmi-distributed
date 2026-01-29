package com.ninjabooks;

import com.ninjabooks.book.BookService;
import com.ninjabooks.common.RemoteBookException;
import com.ninjabooks.user.UserService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.logging.Logger;

/**
 * BookStore Client to lookup the BookService and UserService from RMI registry and invoke their method.
 * RMI Client to consume Book Service and User Service
 */
public class BookStoreClient {

    private static final Logger LOGGER = Logger.getLogger(BookStoreClient.class.getName());

    public static void main(String[] args) {

        try {

            String[] books_isbns = {"978-0133859034", "978-0321125217", "978-0201633610"};
            String[] users_ids = {"U001", "U002", "U004"};

            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BookService service = (BookService) registry.lookup("BookService");

            for (String book_isbn : books_isbns) {
                String title = service.getBookTitle(book_isbn);
                System.out.println("For the ISBN: " + book_isbn + " Book found with title: " + title);

                String author = service.getAuthor(book_isbn);
                System.out.println("Author for ISBN: " + book_isbn + " is " + author);
            }

            // add a new book
            boolean added = service.addBook("978-0596007126", "Head First Design Patterns", "Eric Freeman");
            System.out.println("Added new book? " + added);


            Registry userRegistry = LocateRegistry.getRegistry("localhost", 1100);
            UserService userService = (UserService) userRegistry.lookup("UserService");

            for (String uid : users_ids) {
                String userName = userService.getUserName(uid);
                System.out.println("User name for ID:" + uid + " is " + userName);
            }


            try {
                service.getBookTitle("INVALID-ISBN");
            } catch (RemoteBookException e) {
                LOGGER.warning("Expected error: " + e.getMessage());
                System.out.println("Handled error: " + e.getMessage());
            }

            try {
                service.addBook("978-0133859034", "Duplicate", "Duplicate");
            } catch (RemoteBookException e) {
                LOGGER.warning("Expected error: " + e.getMessage());
                System.out.println("Handled error: " + e.getMessage());
            }


        } catch (RemoteBookException e) {
            LOGGER.severe("Client exception: " + e);
        } catch (Exception e) {
            LOGGER.severe("Unexpected exception: " + e);

        }
    }

}
