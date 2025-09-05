package com.example.store.infra;

import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerGlobal {
    public static LoggerGlobal instance = new LoggerGlobal();

    private String level = "DEBUG";

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    private LoggerGlobal() {}

    public void setLevel(String lvl) {
        this.level = (lvl == null ? "DEBUG" : lvl);
    }

    public void log(String msg) {
        String ts = sdf.format(new Date());
        System.out.println("[" + ts + "][" + level + "] " + msg);
    }

    public void debug(String msg) { if ("DEBUG".equals(level)) log(msg); }
}
