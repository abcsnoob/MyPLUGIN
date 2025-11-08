package com.abcsnoob.mc.safetpa.utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.*;
/*
 * StatsManager
 * - Lưu số lần 1 người bị report là 'trapper' (lừa người)
 * - Format YAML: players: {uuid: count}
 * - Expose: addTrapCount(trapperUUID), getTopTrappers(n)
 */
public class StatsManager {
    private static FileConfiguration cfg;
    private static File file;

    public static void load(File f) {
        try {
            file = f;
            if (!file.exists()) {
                if (!file.getParentFile().exists()) file.getParentFile().mkdirs();
                file.createNewFile();
                cfg = new YamlConfiguration();
                cfg.set("players", new HashMap<String, Integer>());
                cfg.save(file);
            } else {
                cfg = YamlConfiguration.loadConfiguration(file);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save(File f) {
        try {
            if (cfg != null) cfg.save(f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addTrapCount(java.util.UUID uuid) {
        String path = "players."+uuid.toString();
        int val = cfg.getInt(path, 0);
        cfg.set(path, val+1);
        try { cfg.save(file); } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<java.util.Map.Entry<String,Integer>> getTopTrappers(int n) {
        Map<String,Integer> map = new HashMap<>();
        if (cfg == null) return new ArrayList<>();
        if (cfg.getConfigurationSection("players") == null) return new ArrayList<>();
        for (String k : cfg.getConfigurationSection("players").getKeys(false)) {
            map.put(k, cfg.getInt("players." + k));
        }
        List<Map.Entry<String,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a,b)->b.getValue() - a.getValue());
        if (list.size() > n) return list.subList(0,n);
        return list;
    }
}
