package com.ninjabooks.book;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Book Server to bind the BookService implementation to RMI registry. RMI Server to host Book Service
 */
public class BookServer {
    public static void main(String[] args) {

        try {

            BookService service = new BookServiceImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("BookService", service);
            System.out.println("BookService bound in registry");

        } catch (Exception e) {
            System.err.println("Server exception: " + e);
        }

    }
}
