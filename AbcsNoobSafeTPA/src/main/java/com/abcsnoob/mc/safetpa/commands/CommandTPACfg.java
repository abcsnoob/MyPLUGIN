package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import com.abcsnoob.mc.safetpa.utils.LangManager;

/*
 * CommandTPACfg
 * - /tpacfg enable|disable
 * - Placeholder lưu cấu hình bật/tắt cho người chơi (dev có thể lưu vào file nếu cần)
 */
public class CommandTPACfg implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length==0) {
            sender.sendMessage("Sử dụng: /tpacfg enable|disable");
            return true;
        }
        String sub = args[0].toLowerCase();
        if (sub.equals("enable")) {
            sender.sendMessage(LangManager.get("messages.safe_enabled") + " (placeholder)");
        } else if (sub.equals("disable")) {
            sender.sendMessage(LangManager.get("messages.safe_disabled") + " (placeholder)");
        } else {
            sender.sendMessage("Sử dụng: /tpacfg enable|disable");
        }
        return true;
    }
}
