package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

/*
 * CommandAdminConfig
 * - /abcstpasafeconfig
 * - Placeholder: hiện config hoặc mở GUI config nếu muốn
 */
public class CommandAdminConfig implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("abcs.safetpa.admin")) {
            sender.sendMessage("Bạn không có quyền.");
            return true;
        }
        sender.sendMessage("[AdminConfig] Placeholder - mở file config.yml để chỉnh.");
        return true;
    }
}
