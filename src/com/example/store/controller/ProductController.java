package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.factory.RepositoryFactory.RepositoryType;
import com.example.store.infra.Config;
import com.example.store.infra.LoggerGlobal;
import com.example.store.model.Product;
import com.example.store.persistence.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class ProductController implements Cloneable {

    private static ProductController instance = null;

    private final ProductRepository repo = (ProductRepository) RepositoryFactory
            .createRepository(RepositoryType.PRODUCT);

    private final List<Product> cache = new ArrayList<>();

    private ProductController() {
        LoggerGlobal.getInstance().debug("ProductController criado com repo: " + repo);
    }

    public static ProductController getInstance() {
        if (instance == null) {
            instance = new ProductController();
        }

        return instance;
    }

    public Product createBasicProduct(String id, String name) {
        LoggerGlobal.getInstance().setLevel("INFO");

        Product p = new Product();
        p.setId(id);
        p.setName(name);
        cache.add(p);
        return p;
    }

    public Product duplicate(Product original) {
        if (original == null)
            return null;
        Product copy = original.clone();
        LoggerGlobal.getInstance().log("Produto duplicado (possível compartilhamento de estado interno)");

        return copy;
    }

    public String currentMode() {
        return Config.getInstance().getPersistence();
    }
}
