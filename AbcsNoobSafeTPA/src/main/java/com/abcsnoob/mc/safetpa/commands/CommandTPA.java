package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandException;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.abcsnoob.mc.safetpa.utils.CooldownManager;
import com.abcsnoob.mc.safetpa.utils.TpaManager;
import com.abcsnoob.mc.safetpa.utils.ConfigManager;
import com.abcsnoob.mc.safetpa.utils.LangManager;
import com.abcsnoob.mc.safetpa.data.TpaRequest;
import java.util.UUID;
import java.util.HashMap;

/*
 * CommandTPA
 * - /tpa <player>
 * - Kiểm tra cooldown, tạo TpaRequest (lưu vị trí target để detect move)
 */
public class CommandTPA implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Chỉ người chơi mới dùng được lệnh này.");
            return true;
        }
        Player p = (Player) sender;
        int cooldown = ConfigManager.getCooldown();

        if (args.length < 1) {
            p.sendMessage("Sử dụng: /tpa <player>");
            return true;
        }
        if (CooldownManager.isOnCooldown(p.getUniqueId(), cooldown)) {
            HashMap<String, String> map = new HashMap<>();
            map.put("time", String.valueOf(CooldownManager.getRemaining(p.getUniqueId())));
            p.sendMessage(LangManager.format("messages.tpa_cooldown", map));
            return true;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            p.sendMessage("Người chơi không có hoặc offline.");
            return true;
        }
        // Lưu request
        TpaRequest r = new TpaRequest(p.getUniqueId(), target.getUniqueId(), target.getLocation());
        TpaManager.addRequest(r);

        // Gửi thông báo
        HashMap<String, String> targetMap = new HashMap<>();
        targetMap.put("sender", p.getName());
        target.sendMessage(LangManager.format("messages.tpa_received", targetMap));

        HashMap<String, String> senderMap = new HashMap<>();
        senderMap.put("target", target.getName());
        p.sendMessage(LangManager.format("messages.tpa_sent", senderMap));

        CooldownManager.setCooldown(p.getUniqueId(), cooldown);
        return true;
    }
}
