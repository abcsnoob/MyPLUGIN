package com.abcsnoob.mc.safetpa.utils;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import java.util.Random;

/*
 * RTPUtil
 * - Dịch chuyển ngẫu nhiên an toàn: thử rtpAttempts lần, tìm location an toàn (highest block).
 * - Lưu ý: phương pháp đơn giản; có thể tích hợp với plugin RTP nâng cao nếu muốn.
 */
public class RTPUtil {

    public static boolean safeRTP(Player player, int attempts, int range) {
        World world = player.getWorld();
        Random rand = new Random();
        for (int i=0;i<attempts;i++) {
            int x = rand.nextInt(range*2) - range;
            int z = rand.nextInt(range*2) - range;
            int highest = world.getHighestBlockYAt(x, z);
            Location loc = new Location(world, x + 0.5, highest + 1, z + 0.5);
            if (TrapDetector.isSafe(loc)) {
                player.teleport(loc);
                return true;
            }
        }
        return false;
    }
}
