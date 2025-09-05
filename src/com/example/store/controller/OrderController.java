package com.example.store.controller;

import com.example.store.factory.RepositoryFactory;
import com.example.store.factory.RepositoryFactory.RepositoryType;
import com.example.store.factory.ConnectionFactory;
import com.example.store.infra.Config;
import com.example.store.infra.LoggerGlobal;
import com.example.store.model.Item;
import com.example.store.model.Order;
import com.example.store.persistence.Connection;
import com.example.store.persistence.OrderRepository;

public class OrderController {

    private final Connection connection = ConnectionFactory.get();

    private final OrderRepository repo = (OrderRepository) RepositoryFactory.createRepository(RepositoryType.ORDER);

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
        if (o == null)
            return;
        Item i = new Item();
        i.setId("CTRL-AUTO");
        i.setDescription("Inserido pelo controller");
        o.getItems().add(i);
    }

    public void save(Order o) {
        LoggerGlobal.getInstance().log("Salvando pedido modo=" + Config.getInstance().getPersistence());

        repo.save(o);

        connection.execute("COMMIT;");
    }
}
