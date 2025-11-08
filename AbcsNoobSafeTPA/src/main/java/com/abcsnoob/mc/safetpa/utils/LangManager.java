package com.abcsnoob.mc.safetpa.utils;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.io.IOException;

/*
 * LangManager
 * - Tải file ngôn ngữ (hiện chỉ hỗ trợ vi-vn.yml)
 * - get(key) trả về chuỗi hoặc key nếu không tìm thấy
 */
public class LangManager {
    private static YamlConfiguration lang;

    public static void load(File dataFolder) {
        try {
            File dir = new File(dataFolder, "lang");
            if (!dir.exists()) dir.mkdirs();
            File f = new File(dir, "vi-vn.yml");
            if (!f.exists()) {
                // Nếu file ngôn ngữ chưa có, copy từ resource (đã có in resources)
                java.nio.file.Files.copy(LangManager.class.getResourceAsStream("/lang/vi-vn.yml"), f.toPath());
            }
            lang = YamlConfiguration.loadConfiguration(f);
        } catch (Exception e) {
            e.printStackTrace();
            lang = new YamlConfiguration();
        }
    }

    public static String get(String key) {
        if (lang == null) return key;
        String s = lang.getString(key);
        return s == null ? key : s;
    }

    public static String format(String key, java.util.Map<String, String> placeholders) {
        String raw = get(key);
        for (java.util.Map.Entry<String, String> e : placeholders.entrySet()) {
            raw = raw.replace("{" + e.getKey() + "}", e.getValue());
        }
        return raw;
    }
}
