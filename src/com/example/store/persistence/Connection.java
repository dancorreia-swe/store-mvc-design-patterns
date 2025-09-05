package com.example.store.persistence;

/**
 * Common interface for all connection implementations
 */
public interface Connection {
    /**
     * Returns the connection type name for identification
     */
    String getType();

    /**
     * Executes a SQL statement
     */
    void execute(String sql);
}
