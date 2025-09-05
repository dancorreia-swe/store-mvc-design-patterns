package com.example.store.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String customerId;
    private List<Item> items = new ArrayList<>();

    public Order() {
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
    }

    public Order(String id, String customerId) {
        this(id);
        this.customerId = customerId;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    public void addItem(Item item) {
        if (item != null) {
            this.items.add(item);
        }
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
