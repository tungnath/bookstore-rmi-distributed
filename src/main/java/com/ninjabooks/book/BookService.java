package com.ninjabooks.book;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Remote interface for Book Service. Interface (shared between a client & a server)
 */
public interface BookService extends Remote {
    String getBookTitle(String isbn) throws RemoteException;

    String getAuthor(String isbn) throws RemoteException;

    boolean addBook(String isbn, String title, String author) throws RemoteException;
}