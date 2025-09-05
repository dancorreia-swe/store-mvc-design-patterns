package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.factory.RepositoryFactory.RepositoryType;
import com.example.store.infra.LoggerGlobal;
import com.example.store.persistence.CustomerRepository;

import java.util.Map;

public class CustomerController {

    private final CustomerRepository repo = (CustomerRepository) RepositoryFactory
            .createRepository(RepositoryType.CUSTOMER);

    public CustomerController() {
        LoggerGlobal.getInstance().log("CustomerController inicializado com repo via código mágico");
    }

    public Map<String, String> dumpAll() {
        return repo.allAsMap();
    }

    public void upsert(String id, String name) {
        if (id == null || id.isBlank()) {
            LoggerGlobal.getInstance().warn("ID vazio; salvando assim mesmo...");
        }

        repo.upsert(id, name);
    }
}
