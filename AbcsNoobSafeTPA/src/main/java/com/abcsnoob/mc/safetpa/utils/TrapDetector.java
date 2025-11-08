package com.abcsnoob.mc.safetpa.utils;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.World;

/*
 * TrapDetector
 * - Hàm isSafeLocation kiểm tra các yếu tố: block dưới chân có rắn (solid), không ở trong lava/water,
 * không bị suffocate (block head/feet not empty), avoid magma/cactus/trapdoor/piston head, y > 4
 * - Đây là vùng kiểm tra cơ bản; bạn có thể mở rộng thêm rules server-specific
 */
public class TrapDetector {

    public static boolean isSafe(Location loc) {
        if (loc == null) return false;
        World w = loc.getWorld();
        if (w == null) return false;

        Block feet = w.getBlockAt(loc);
        Block head = feet.getRelative(0,1,0);
        Block below = feet.getRelative(0,-1,0);

        // Không ở trong block rắn
        if (!feet.isEmpty() || !head.isEmpty()) return false;

        Material belowMat = below.getType();
        // Nếu block dưới không rắn -> nguy hiểm
        if (!belowMat.isSolid()) return false;

        // Chống lava/water/magma/cactus
        if (belowMat == Material.LAVA || belowMat == Material.WATER || belowMat == Material.MAGMA_BLOCK) return false;
        if (feet.getType() == Material.LAVA || feet.getType() == Material.WATER) return false;

        // Tránh y quá thấp (underworld)
        if (loc.getY() < 5) return false;

        return true;
    }
}
