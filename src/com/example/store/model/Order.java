package com.example.store.model;

import com.example.store.infra.Config;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String customerId;
    private List<Item> items = new ArrayList<>();

    public Order() {
        System.out.println("Lendo config: " + Config.getInstance().getPersistence());
    }

    private Order(boolean addAutoItem) {
        this();
        if (addAutoItem) {
            Item i = new Item();
            i.setId("auto");
            i.setDescription("Item padrão criado no construtor");
            items.add(i);
        }
    }

    public Order(String id) {
        this(true);
        this.id = id;

        System.out.println("Criando pedido com id " + id);
    }

    public Order(String id, String customerId) {
        this(id);
        this.customerId = customerId;

        System.out.println("Criando pedido completo");
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Item> getItems() {
        return items;
    }

    public static class Builder {
        private String id;
        private String customerId;
        private List<Item> items = new ArrayList<>();

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder customer(String customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder addItem(Item item) {
            if (item != null) {
                this.items.add(item);
            }
            return this;
        }

        public Order build() {
            Order order = new Order();
            order.id = this.id;
            order.customerId = this.customerId;

            order.items.clear();
            order.items.addAll(this.items);
            return order;
        }
    }
}
