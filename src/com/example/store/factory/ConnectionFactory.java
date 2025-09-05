package com.example.store.factory;

import com.example.store.infra.Config;
import com.example.store.persistence.InMemoryConnection;

public class ConnectionFactory {
    public static Object get() {
        String mode = Config.getInstance().getPersistence();

        if ("JDBC".equals(mode)) {
            return new InMemoryConnection();
        }

        return new InMemoryConnection();
    }


    public static Object newConnection() {
        return new InMemoryConnection();
    }
}
