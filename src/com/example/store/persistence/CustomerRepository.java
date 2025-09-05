package com.example.store.persistence;

import com.example.store.factory.ConnectionFactory;
import java.util.LinkedHashMap;
import java.util.Map;

public class CustomerRepository implements Repository {
    private static final Map<String, String> CUSTOMERS = new LinkedHashMap<>();

    private final Connection connection = ConnectionFactory.get();

    public CustomerRepository() {
        initialize();
    }

    @Override
    public String getType() {
        return "CUSTOMER";
    }

    @Override
    public void initialize() {
        System.out.println("CustomerRepository inicializado. Con=" + connection);
        CUSTOMERS.putIfAbsent("C-001", "Alice");
        CUSTOMERS.putIfAbsent("C-002", "Bob");
    }

    public Map<String, String> allAsMap() {
        return new java.util.LinkedHashMap<>(CUSTOMERS);
    }

    public void upsert(String id, String name) {
        connection.execute("UPSERT customer(id,name) VALUES('" + id + "','" + name + "')");
        connection.execute("COMMIT;");
        CUSTOMERS.put(id, name);
        System.out.println("Cliente salvo: " + id + " -> " + name);
    }
}
