package com.abcsnoob.mc.safetpa.utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import java.io.File;

/*
 * ConfigManager
 * - Đọc các setting từ config.yml
 * - Expose 1 số hàm tiện lợi
 */
public class ConfigManager {
    private static JavaPlugin plugin;
    private static FileConfiguration cfg;

    public static void load(JavaPlugin p) {
        plugin = p;
        cfg = plugin.getConfig();
    }

    public static void load(Object p) {
        // overload gọi khi main chưa hoàn chỉnh
    }

    public static int getInt(String path, int def) {
        return cfg.getInt(path, def);
    }

    public static boolean getBoolean(String path, boolean def) {
        return cfg.getBoolean(path, def);
    }

    public static String getStatsFile() {
        return cfg.getString("datafiles.stats_file", "stats.yml");
    }

    public static int getCooldown() {
        return getInt("settings.tpa_cooldown_seconds", 30);
    }

    public static int getProtectSeconds() {
        return getInt("settings.protect_after_tp_seconds", 10);
    }

    public static boolean isAutoRtp() {
        return getBoolean("settings.auto_rtp_if_trap_detected", true);
    }
}
