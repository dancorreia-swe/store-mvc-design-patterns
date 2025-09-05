package com.example.store.infra;

public class Config {
    private static final Config instance = new Config();

    private String persistence = "IN_MEMORY"; // valores esperados: IN_MEMORY, JDBC
    private String logLevel = "DEBUG"; // DEBUG/INFO/WARN/ERROR
    private String jdbcUrl = "jdbc:postgresql://localhost:5432/store";
    private String jdbcUser = "user";
    private String jdbcPass = "pass";

    private Config() {
    }

    public static Config getInstance() {
        return instance;
    }

    // Getters and setters
    public String getPersistence() {
        return persistence;
    }

    public void setPersistence(String persistence) {
        this.persistence = persistence;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public String getJdbcUrl() {
        return jdbcUrl;
    }

    public void setJdbcUrl(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public String getJdbcUser() {
        return jdbcUser;
    }

    public void setJdbcUser(String jdbcUser) {
        this.jdbcUser = jdbcUser;
    }

    public String getJdbcPass() {
        return jdbcPass;
    }

    public void setJdbcPass(String jdbcPass) {
        this.jdbcPass = jdbcPass;
    }
}
