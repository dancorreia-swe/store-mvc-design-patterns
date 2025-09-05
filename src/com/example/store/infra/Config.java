package com.example.store.infra;

public class Config {
    public static Config instance = new Config();

    public String persistence = "IN_MEMORY"; // valores esperados: IN_MEMORY, JDBC
    public String logLevel = "DEBUG";        // DEBUG/INFO/WARN/ERROR
    public String jdbcUrl = "jdbc:postgresql://localhost:5432/store";
    public String jdbcUser = "user";
    public String jdbcPass = "pass";

    private Config() {}
}
