package com.abcsnoob.mc.safetpa.events;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import com.abcsnoob.mc.safetpa.utils.TpaManager;
import com.abcsnoob.mc.safetpa.data.TpaRequest;
import org.bukkit.entity.Player;
import org.bukkit.Location;

/*
 * PlayerMoveListener
 * - Nếu player có request TPA đang chờ và họ di chuyển hơn 1 block -> hủy request
 * - (Ngăn việc đổi vị trí để trap)
 */
public class PlayerMoveListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (!TpaManager.hasRequest(p.getUniqueId())) return;

        TpaRequest r = TpaManager.getRequestFor(p.getUniqueId());
        Location old = r.getSavedTargetLocation();
        Location now = p.getLocation();
        // Kiểm tra di chuyển trên mặt phẳng XZ (y=0) hoặc di chuyển > 1.0 block
        if (old.distance(now) > 1.0) {
            // Hủy request nếu người nhận di chuyển
            TpaManager.removeRequest(p.getUniqueId());
            p.sendMessage(com.abcsnoob.mc.safetpa.utils.LangManager.get("messages.tpa_cooldown"));
        }
    }
}
