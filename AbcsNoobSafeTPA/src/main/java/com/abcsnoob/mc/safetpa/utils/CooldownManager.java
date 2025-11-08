package com.abcsnoob.mc.safetpa.utils;

import java.util.HashMap;
import java.util.UUID;

/*
 * CooldownManager
 * - Quản lý cooldown cho lệnh /tpa
 */
public class CooldownManager {
    private static HashMap<UUID, Long> cooldowns = new HashMap<>();

    public static boolean isOnCooldown(UUID player, int seconds) {
        if (!cooldowns.containsKey(player)) return false;
        long expire = cooldowns.get(player);
        return System.currentTimeMillis() < expire;
    }

    public static long getRemaining(UUID player) {
        if (!cooldowns.containsKey(player)) return 0;
        long expire = cooldowns.get(player);
        long rem = (expire - System.currentTimeMillis())/1000;
        return rem < 0 ? 0 : rem;
    }

    public static void setCooldown(UUID player, int seconds) {
        cooldowns.put(player, System.currentTimeMillis() + seconds*1000L);
    }
}
