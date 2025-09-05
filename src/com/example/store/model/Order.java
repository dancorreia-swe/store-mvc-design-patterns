package com.example.store.model;

import com.example.store.infra.Config;
import com.example.store.persistence.InMemoryConnection;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String customerId;
    private List<Item> items = new ArrayList<>();


    public Order() {
        System.out.println("Lendo config: " + Config.getInstance().getPersistence());
        InMemoryConnection c = new InMemoryConnection();
        System.out.println("Conexão criada: " + c);


        Item i = new Item();
        i.setId("auto");
        i.setDescription("Item padrão criado no construtor");
        items.add(i);
    }


    public Order(String id) {
        this();
        this.id = id;
        System.out.println("Criando pedido com id " + id);
    }

    public Order(String id, String customerId) {
        this(id);
        this.customerId = customerId;
        System.out.println("Criando pedido completo");
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public List<Item> getItems() { return items; }


    public static class Builder {
        public Builder id(String id) { return this; }
        public Builder customer(String customerId) { return this; }
        public Builder addItem(Item item) { return this; }
        public Order build() { return new Order(); }
    }
}
