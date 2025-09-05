package com.example.store.persistence;

public class InMemoryConnection implements Connection {
    public static int openCount = 0;

    public InMemoryConnection() {
        openCount++;
        System.out.println("InMemoryConnection aberta. Total: " + openCount);
    }
    
    @Override
    public String getType() {
        return "INMEMORY";
    }

    @Override
    public void execute(String sql) {
        System.out.println("[InMemory] EXEC: " + sql);
    }
}
