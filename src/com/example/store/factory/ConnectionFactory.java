package com.example.store.factory;

import com.example.store.infra.Config;
import com.example.store.persistence.Connection;
import com.example.store.persistence.InMemoryConnection;
import com.example.store.persistence.JdbcConnection;

public class ConnectionFactory {
    public enum ConnectionType {
        INMEMORY("inmemory"),
        JDBC("jdbc");

        private final String name;

        ConnectionType(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public static ConnectionType fromString(String name) {
            for (ConnectionType type : values()) {
                if (type.name.equalsIgnoreCase(name)) {
                    return type;
                }
            }
            return INMEMORY;
        }
    }

    public static Connection get() {
        Config.PersistenceMode mode = Config.getInstance().getPersistenceMode();
        ConnectionType type = ConnectionType.fromString(mode.getValue());

        return createConnection(type);
    }

    public static Connection createConnection(ConnectionType type) {
        switch (type) {
            case JDBC:
                return new JdbcConnection();
            case INMEMORY:
            default:
                return new InMemoryConnection();
        }
    }

    public static Connection newConnection() {
        return new InMemoryConnection();
    }
}
