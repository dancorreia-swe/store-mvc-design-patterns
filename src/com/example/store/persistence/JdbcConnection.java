package com.example.store.persistence;

public class JdbcConnection implements Connection {
    public static int openCount = 0;

    public JdbcConnection() {
        openCount++;
        System.out.println("JdbcConnection aberta. Total: " + openCount);
    }

    @Override
    public String getType() {
        return "JDBC";
    }

    @Override
    public void execute(String sql) {
        System.out.println("[JDBC] EXEC: " + sql);
    }
}
