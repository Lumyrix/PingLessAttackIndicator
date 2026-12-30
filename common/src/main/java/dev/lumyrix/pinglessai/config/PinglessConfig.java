package dev.lumyrix.pinglessai.config;

public class PinglessConfig {
    private static volatile boolean enabled = true;

    private PinglessConfig() {}

    public static boolean isEnabled() { return enabled; }
    public static void setEnabled(boolean value) { enabled = value; }
}
