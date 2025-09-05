package com.example.store.view;

import com.example.store.factory.ConnectionFactory;
import com.example.store.factory.RepositoryFactory;
import com.example.store.infra.Config;
import com.example.store.infra.LoggerGlobal;
import com.example.store.model.Product;
import com.example.store.controller.ProductController;
import com.example.store.controller.OrderController;
import com.example.store.controller.CustomerController;
import com.example.store.model.Order;
import com.example.store.persistence.Repository;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // — 1) Produto / cache / clone —
        ProductController pc = ProductController.getInstance();
        Product p1 = pc.createBasicProduct("P-001", "Caneca");
        List<String> attrs = new ArrayList<>();
        attrs.add("ceramica");
        attrs.add("300ml");
        p1.setAttributes(attrs);

        Product p2 = pc.duplicate(p1);
        p2.getAttributes().add("branca");

        System.out.println("A) P1 attrs: " + p1.getAttributes());
        System.out.println("A) P2 attrs: " + p2.getAttributes());
        System.out.println("A) Mesma lista? " + (p1.getAttributes() == p2.getAttributes()));
        System.out.println("A) Hash attrs P1/P2: " + System.identityHashCode(p1.getAttributes()) +
                " / " + System.identityHashCode(p2.getAttributes()));

        // — 2) Logger / níveis / side-effects —
        LoggerGlobal.getInstance().setLevel("DEBUG");

        LoggerGlobal.getInstance().debug("B) debug antes");
        LoggerGlobal.getInstance().log("B) log (nível atual)");

        // - Esse metódo troca o level para INFO
        pc.createBasicProduct("P-002", "Copo");
        LoggerGlobal.getInstance().debug("B) debug depois");

        // — 3) Config / ConnectionFactory / modo persistência —
        System.out.println("C) Modo atual (controller): " + pc.currentMode());
        System.out.println("C) ConnectionFactory.get() => " + ConnectionFactory.get().getClass().getSimpleName());

        Config.getInstance().setPersistence(Config.PersistenceMode.JDBC);
        System.out.println("C) Modo depois de setar JDBC: " + pc.currentMode());
        System.out
                .println("C) ConnectionFactory.get() (JDBC) => " + ConnectionFactory.get().getClass().getSimpleName());

        // — 4) RepositoryFactory / Factory Method Pattern —
        Repository productRepo = RepositoryFactory.createRepository(RepositoryFactory.RepositoryType.PRODUCT);
        Repository customerRepo = RepositoryFactory.createRepository(RepositoryFactory.RepositoryType.CUSTOMER);
        Repository orderRepo = RepositoryFactory.createRepository("order");

        System.out.println("D) Product Repository: " + productRepo.getClass().getSimpleName() + " (Type: "
                + productRepo.getType() + ")");
        System.out.println("D) Customer Repository: " + customerRepo.getClass().getSimpleName() + " (Type: "
                + customerRepo.getType() + ")");
        System.out.println("D) Order Repository: " + orderRepo.getClass().getSimpleName() + " (Type: "
                + orderRepo.getType() + ")");

        // — 5) Orders / builder vs telescoping / itens “auto” —
        OrderController oc = new OrderController();

        Order o1 = oc.createOrderTelescoping("O-001", "C-001");
        oc.addAutoItem(o1);
        oc.save(o1);
        System.out.println("E) O-001 itens: " + o1.getItems().size());

        Order o2 = oc.createOrderWithBuilder("O-002", "C-002");
        oc.save(o2);
        System.out.println("E) O-002 itens: " + o2.getItems().size());

        // — 6) CustomerController / exposição de estrutura interna —
        CustomerController cc = new CustomerController();
        System.out.println("F) Customers snapshot (size): " + cc.dumpAll().size());
        var mapa = cc.dumpAll();
        mapa.put("C-999", "PlaceHolder");
        System.out.println("F) Customers após alteração externa (size): " + cc.dumpAll().size());

        // — 7) Mais um controller só para "usar" recursos —
        ProductController outroPc = ProductController.getInstance();
        System.out.println("G) Outro controller (singleton): " + outroPc);
        System.out.println("G) Mesma instância? " + (pc == outroPc));

        System.out.println("Fim.");
    }
}
