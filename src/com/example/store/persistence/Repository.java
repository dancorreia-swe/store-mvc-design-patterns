package com.example.store.persistence;

/**
 * Common interface for all repository implementations
 */
public interface Repository {
    /**
     * Returns the repository type name for identification
     */
    String getType();
    
    /**
     * Initializes the repository
     */
    void initialize();
}
