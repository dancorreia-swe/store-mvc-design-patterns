package com.example.store.persistence;

import com.example.store.factory.ConnectionFactory;
import com.example.store.infra.Config;
import com.example.store.model.Item;
import com.example.store.model.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements Repository {
    private static final List<Order> ORDERS = new ArrayList<>();

    private final String mode = Config.getInstance().getPersistence();

    private final Connection connection = ConnectionFactory.get();

    public OrderRepository() {
        initialize();
    }

    @Override
    public String getType() {
        return "ORDER";
    }

    @Override
    public void initialize() {
        System.out.println("OrderRepository (" + mode + ")");
    }

    public void save(Order o) {
        if (o != null && o.getItems().isEmpty()) {
            System.out.println("Ordem sem itens - adicionando item de fallback no repository");
            Item auto = new Item();
            auto.setId("AUTO-ITEM");
            auto.setDescription("Gerado no repository como fallback");
            o.addItem(auto);
        }

        connection.execute("INSERT order(id,customer,items) VALUES(...)");
        connection.execute("COMMIT;");
        ORDERS.add(o);
    }

    public List<Order> findAll() {
        return new java.util.ArrayList<>(ORDERS);
    }
}
