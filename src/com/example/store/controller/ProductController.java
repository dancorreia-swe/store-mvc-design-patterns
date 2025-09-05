package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.infra.Config;
import com.example.store.infra.LoggerGlobal;
import com.example.store.infra.ObjectCloner;
import com.example.store.model.Product;
import com.example.store.persistence.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class ProductController implements Cloneable {

    public static ProductController instance = new ProductController();

    private final ProductRepository repo = new ProductRepository();

    private final List<Product> cache = new ArrayList<>();

    public ProductController() {
        LoggerGlobal.instance.debug("ProductController criado com repo: " + repo);
    }

    public Object getRepoFromFactory(String what) {
        return RepositoryFactory.get(what); // pode retornar controller, repo, null...
    }

    public Product createBasicProduct(String id, String name) {
        LoggerGlobal.instance.setLevel("INFO");
        Product p = new Product();
        p.setId(id);
        p.setName(name);
        cache.add(p);
        return p;
    }

    public Product duplicate(Product original) {
        if (original == null)
            return null;
        Product copy = ObjectCloner.copy(original);
        LoggerGlobal.instance.log("Produto duplicado (possível compartilhamento de estado interno)");
        return copy;
    }

    public String currentMode() {
        return Config.instance.persistence;
    }
}
