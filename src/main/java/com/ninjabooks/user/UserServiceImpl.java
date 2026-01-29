package com.ninjabooks.user;

import com.ninjabooks.common.RemoteBookException;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementation of User Service. Server side implementation of remote interface (UserService)
 */
public class UserServiceImpl extends UnicastRemoteObject implements UserService {

    protected UserServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String getUserName(String userId) throws RemoteBookException {
        if (userId == null) {
            throw new RemoteBookException("Invalid user ID");
        }
        // Mock user data
        switch (userId) {
            case "U001":
                return "Satya Verma";
            case "U002":
                return "Robin Singh";
            case "U003":
                return "Keesha Patel";
            default:
                return "Unknown User";
        }
    }

}
