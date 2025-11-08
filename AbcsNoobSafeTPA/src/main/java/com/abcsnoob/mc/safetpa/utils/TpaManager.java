package com.abcsnoob.mc.safetpa.utils;

import com.abcsnoob.mc.safetpa.data.TpaRequest;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

/*
 * TpaManager
 * - Quản lý các request TPA đang chờ
 * - Kiểm tra expire, lưu vị trí target khi gửi request (để detect move)
 */
public class TpaManager {
    private static HashMap<UUID, TpaRequest> requests = new HashMap<>();

    public static void addRequest(TpaRequest r) {
        requests.put(r.getTarget(), r);
    }

    public static TpaRequest getRequestFor(UUID target) {
        return requests.get(target);
    }

    public static void removeRequest(UUID target) {
        requests.remove(target);
    }

    public static boolean hasRequest(UUID target) {
        return requests.containsKey(target);
    }

    public static void cleanupExpired(long expireMillis) {
        long now = System.currentTimeMillis();
        for (TpaRequest r : requests.values().toArray(new TpaRequest[0])) {
            if (now - r.getCreatedAt() > expireMillis) {
                requests.remove(r.getTarget());
                Player t = Bukkit.getPlayer(r.getTarget());
                if (t!=null) t.sendMessage(LangManager.get("messages.tpa_cooldown"));
            }
        }
    }
}
