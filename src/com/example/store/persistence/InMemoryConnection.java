package com.example.store.persistence;

public class InMemoryConnection {
    public static int openCount = 0;

    public InMemoryConnection() {
        openCount++;
        System.out.println("InMemoryConnection aberta. Total: " + openCount);
    }

    public void execute(String sql) {
        System.out.println("[InMemory] EXEC: " + sql);
    }
}
