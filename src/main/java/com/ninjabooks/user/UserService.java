package com.ninjabooks.user;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Remote interface for User Service. Interface (shared between a client & a server)
 */
public interface UserService extends Remote {
    String getUserName(String userId) throws RemoteException;
}


