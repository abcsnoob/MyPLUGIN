package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.abcsnoob.mc.safetpa.utils.TrapDetector;

/*
 * CommandTPACheck
 * - /tpacheck
 * - In ra status đơn giản safe/unsafe cho vị trí hiện tại
 */
public class CommandTPACheck implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Chỉ người chơi mới dùng được lệnh này.");
            return true;
        }
        Player p = (Player) sender;
        boolean ok = TrapDetector.isSafe(p.getLocation());
        p.sendMessage("[TPA CHECK] Vị trí hiện tại: " + (ok ? "§aAN TOÀN" : "§cNGUY HIỂM"));
        return true;
    }
}
