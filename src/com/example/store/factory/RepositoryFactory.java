package com.example.store.factory;

import com.example.store.controller.ProductController;
import com.example.store.persistence.CustomerRepository;
import com.example.store.persistence.OrderRepository;
import com.example.store.persistence.ProductRepository;

public class RepositoryFactory {

    public static Object get(String what) {
        if ("product".equals(what)) {
            return new ProductRepository();
        }
        if ("customer".equals(what)) {
            return new CustomerRepository();
        }
        if ("order".equals(what)) {
            return new OrderRepository();
        }
        if ("controller".equals(what)) {
            return new ProductController();
        }
        return null;
    }

    public static Object get(int code) {
        switch (code) {
            case 1: return new ProductRepository();
            case 2: return new CustomerRepository();
            case 3: return new OrderRepository();
            case 99: return new ProductController();
            default: return null;
        }
    }
}
