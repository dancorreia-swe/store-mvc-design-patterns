package com.example.store.persistence;

import com.example.store.factory.ConnectionFactory;
import com.example.store.infra.Config;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements Repository {
    private static final List<String> PRODUCTS = new ArrayList<>();

    private final Connection connection = ConnectionFactory.get();

    public ProductRepository() {
        initialize();
    }

    @Override
    public String getType() {
        return "PRODUCT";
    }

    @Override
    public void initialize() {
        System.out.println("ProductRepository criado com modo: " + Config.getInstance().getPersistence());
        if (PRODUCTS.isEmpty()) {
            PRODUCTS.add("DefaultProduct-A");
            PRODUCTS.add("DefaultProduct-B");
        }
    }

    public List<String> findAllNames() {
        return new java.util.ArrayList<>(PRODUCTS);
    }

    public void saveName(String name) {
        connection.execute("INSERT INTO product(name) VALUES('" + name + "')");
        connection.execute("COMMIT;");
        PRODUCTS.add(name);
    }
}
