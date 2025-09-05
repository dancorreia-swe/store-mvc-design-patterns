package com.example.store.factory;

import com.example.store.persistence.CustomerRepository;
import com.example.store.persistence.OrderRepository;
import com.example.store.persistence.ProductRepository;
import com.example.store.persistence.Repository;

public class RepositoryFactory {

    public enum RepositoryType {
        PRODUCT("product"),
        CUSTOMER("customer"),
        ORDER("order");

        private final String name;

        RepositoryType(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public static RepositoryType fromString(String name) {
            for (RepositoryType type : values()) {
                if (type.name.equalsIgnoreCase(name)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown repository type: " + name);
        }
    }

    public static Repository createRepository(RepositoryType type) {
        switch (type) {
            case PRODUCT:
                return new ProductRepository();
            case CUSTOMER:
                return new CustomerRepository();
            case ORDER:
                return new OrderRepository();
            default:
                throw new IllegalArgumentException("Unsupported repository type: " + type);
        }
    }

    public static Repository createRepository(String typeName) {
        try {
            RepositoryType type = RepositoryType.fromString(typeName);
            return createRepository(type);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Cannot create repository for type: " + typeName, e);
        }
    }
}
