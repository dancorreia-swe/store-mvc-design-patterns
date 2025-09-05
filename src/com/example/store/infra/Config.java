package com.example.store.infra;

public class Config {
    private static final Config instance = new Config();

    public enum PersistenceMode {
        IN_MEMORY("IN_MEMORY"),
        JDBC("JDBC");

        private final String value;

        PersistenceMode(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static PersistenceMode fromString(String value) {
            for (PersistenceMode mode : values()) {
                if (mode.value.equalsIgnoreCase(value)) {
                    return mode;
                }
            }

            return IN_MEMORY;
        }
    }

    public enum LogLevel {
        DEBUG, INFO, WARN, ERROR
    }

    private PersistenceMode persistence = PersistenceMode.IN_MEMORY;
    private LogLevel logLevel = LogLevel.DEBUG;
    private String jdbcUrl = "jdbc:postgresql://localhost:5432/store";
    private String jdbcUser = "user";
    private String jdbcPass = "pass";

    private Config() {
    }

    public static Config getInstance() {
        return instance;
    }

    public String getPersistence() {
        return persistence.getValue();
    }

    public PersistenceMode getPersistenceMode() {
        return persistence;
    }

    public void setPersistence(String persistence) {
        this.persistence = PersistenceMode.fromString(persistence);
    }

    public void setPersistence(PersistenceMode persistence) {
        this.persistence = persistence;
    }

    public String getLogLevel() {
        return logLevel.name();
    }

    public LogLevel getLogLevelEnum() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        try {
            this.logLevel = LogLevel.valueOf(logLevel.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid log level: " + logLevel + ". Using DEBUG as default.");
            this.logLevel = LogLevel.DEBUG;
        }
    }

    public void setLogLevel(LogLevel logLevel) {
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
