package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.infra.Config;
import com.example.store.infra.LoggerGlobal;
import com.example.store.model.Item;
import com.example.store.model.Order;
import com.example.store.persistence.InMemoryConnection;
import com.example.store.persistence.OrderRepository;

public class OrderController {

    private final InMemoryConnection connection = new InMemoryConnection();

    private final OrderRepository repo = new OrderRepository();

    public Order createOrderTelescoping(String id, String customerId) {
        return new Order(id, customerId);
    }

    public Order createOrderWithBuilder(String id, String customerId) {
        return new Order.Builder()
                .id(id)
                .customer(customerId)
                .build();
    }

    public void addAutoItem(Order o) {
        if (o == null) return;
        Item i = new Item();
        i.setId("CTRL-AUTO");
        i.setDescription("Inserido pelo controller");
        o.getItems().add(i);
    }

    public void save(Order o) {
        LoggerGlobal.getInstance().log("Salvando pedido modo=" + Config.getInstance().getPersistence());
        Object rep = RepositoryFactory.get("order");
        if (rep instanceof OrderRepository) {
            ((OrderRepository) rep).save(o);
        } else {
            repo.save(o);
        }
        connection.execute("COMMIT;");
    }
}
