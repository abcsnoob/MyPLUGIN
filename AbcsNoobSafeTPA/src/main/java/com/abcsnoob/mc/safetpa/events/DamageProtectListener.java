package com.abcsnoob.mc.safetpa.events;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;
import com.abcsnoob.mc.safetpa.utils.ConfigManager;
import com.abcsnoob.mc.safetpa.data.PlayerState; // Cần dùng PlayerState để check

/*
 * DamageProtectListener
 * - Chặn sát thương cho player trong thời gian bảo vệ sau TPA (protect seconds)
 * - TODO: Cần một Map<UUID, PlayerState> trong plugin chính để track.
 */
public class DamageProtectListener implements Listener {

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player)) return;
        Player p = (Player) e.getEntity();
        // TODO: check PlayerState map trong plugin chính.
        // Ví dụ: if (AbcsSafeTPA.getPlayerStateManager().isProtected(p.getUniqueId())) e.setCancelled(true);

        // Placeholder: không làm gì (để dev bổ sung map bảo vệ)
    }
}
