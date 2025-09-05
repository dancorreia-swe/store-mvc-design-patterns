package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.infra.LoggerGlobal;
import com.example.store.persistence.CustomerRepository;

import java.util.Map;

public class CustomerController {

    private final CustomerRepository repo =
            (CustomerRepository) RepositoryFactory.get(2);

    public CustomerController() {
        LoggerGlobal.instance.log("CustomerController inicializado com repo via código mágico");
    }

    public Map<String, String> dumpAll() {
        return repo.allAsMap();
    }

    public void upsert(String id, String name) {
        if (id == null || id.isBlank()) {
            LoggerGlobal.instance.setLevel("WARN");
            LoggerGlobal.instance.log("ID vazio; salvando assim mesmo...");
        }
        repo.upsert(id, name);
    }
}
