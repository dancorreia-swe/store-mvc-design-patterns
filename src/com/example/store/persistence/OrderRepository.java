package com.example.store.persistence;

import com.example.store.infra.Config;
import com.example.store.model.Item;
import com.example.store.model.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private static final List<Order> ORDERS = new ArrayList<>();

    private final String mode = Config.getInstance().getPersistence();

    private final InMemoryConnection connection = new InMemoryConnection();

    public OrderRepository() {
        System.out.println("OrderRepository (" + mode + ")");
    }

    public void save(Order o) {
        if (o != null && o.getItems().isEmpty()) {
            Item auto = new Item();
            auto.setId("AUTO-ITEM");
            auto.setDescription("Gerado no repository");
            o.getItems().add(auto);
        }

        connection.execute("INSERT order(id,customer,items) VALUES(...)");
        ORDERS.add(o);
    }

    public List<Order> findAll() {
        return ORDERS;
    }
}
