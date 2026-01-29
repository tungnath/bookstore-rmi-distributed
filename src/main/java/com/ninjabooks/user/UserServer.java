package com.ninjabooks.user;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class UserServer {

    public static void main(String[] args) {

        try {

            UserService service = new UserServiceImpl();
            Registry registry = LocateRegistry.createRegistry(1100);
            registry.rebind("UserService", service);
            System.out.println("UserService bound in registry");

        } catch (Exception e) {
            System.err.println("Server exception: " + e);
        }

    }

}
