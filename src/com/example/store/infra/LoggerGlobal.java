package com.example.store.infra;

import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerGlobal {
    private static final LoggerGlobal instance = new LoggerGlobal();

    public enum LogLevel {
        DEBUG, INFO, WARN, ERROR
    }

    private LogLevel level = LogLevel.DEBUG;

    private LoggerGlobal() {}

    public static LoggerGlobal getInstance() {
        return instance;
    }

    public void setLevel(String lvl) {
        if (lvl == null) {
            this.level = LogLevel.DEBUG;
            return;
        }

        try {
            this.level = LogLevel.valueOf(lvl.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid log level: " + lvl + ". Valid levels: DEBUG, INFO, WARN, ERROR");
        }
    }

    public void setLevel(LogLevel level) {
        this.level = level;
    }

    public synchronized void log(String msg) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String ts = sdf.format(new Date());
        System.out.println("[" + ts + "][" + level + "] " + msg);
    }

    public void debug(String msg) { 
        if (level == LogLevel.DEBUG) log(msg); 
    }

    public void info(String msg) { 
        if (level.ordinal() <= LogLevel.INFO.ordinal()) log(msg); 
    }

    public void warn(String msg) { 
        if (level.ordinal() <= LogLevel.WARN.ordinal()) log(msg); 
    }

    public void error(String msg) { 
        if (level.ordinal() <= LogLevel.ERROR.ordinal()) log(msg); 
    }
}
