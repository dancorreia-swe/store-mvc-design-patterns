package com.example.store.persistence;

import com.example.store.factory.ConnectionFactory;
import java.util.LinkedHashMap;
import java.util.Map;

public class CustomerRepository {
    private static final Map<String, String> CUSTOMERS = new LinkedHashMap<>();

    private final Object connection = ConnectionFactory.get();

    public CustomerRepository() {
        System.out.println("CustomerRepository inicializado. Con=" + connection);
        CUSTOMERS.putIfAbsent("C-001", "Alice");
        CUSTOMERS.putIfAbsent("C-002", "Bob");
    }

    public Map<String, String> allAsMap() {
        return CUSTOMERS;
    }

    public void upsert(String id, String name) {
        if (connection instanceof InMemoryConnection) {
            ((InMemoryConnection) connection).execute(
                    "UPSERT customer(id,name) VALUES('" + id + "','" + name + "')"
            );
        }
        CUSTOMERS.put(id, name);
        System.out.println("Cliente salvo: " + id + " -> " + name);
    }
}
