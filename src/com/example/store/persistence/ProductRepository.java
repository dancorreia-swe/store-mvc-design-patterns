package com.example.store.persistence;

import com.example.store.factory.ConnectionFactory;
import com.example.store.infra.Config;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static final List<String> PRODUCTS = new ArrayList<>();

    private final Object connection = ConnectionFactory.get();

    public ProductRepository() {
        System.out.println("ProductRepository criado com modo: " + Config.getInstance().getPersistence());
        if (PRODUCTS.isEmpty()) {
            PRODUCTS.add("DefaultProduct-A");
            PRODUCTS.add("DefaultProduct-B");
        }
    }

    public List<String> findAllNames() {
        return PRODUCTS;
    }

    public void saveName(String name) {
        if (connection instanceof InMemoryConnection) {
            ((InMemoryConnection) connection).execute("INSERT INTO product(name) VALUES('" + name + "')");
        }
        PRODUCTS.add(name);
    }
}
