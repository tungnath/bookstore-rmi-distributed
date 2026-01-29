package com.ninjabooks.common;

import java.rmi.RemoteException;

public class RemoteBookException extends RemoteException {
    public RemoteBookException(String message) {
        super(message);
    }
}