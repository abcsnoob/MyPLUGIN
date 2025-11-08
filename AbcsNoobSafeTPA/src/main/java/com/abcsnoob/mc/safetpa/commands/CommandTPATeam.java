package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

/*
 * CommandTPATeam
 * - /tpateam
 * - Placeholder: Gửi TPA tới team (logic team/friends tùy server)
 * - Dev có thể kết nối vào hệ thống team hiện có.
 */
public class CommandTPATeam implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        sender.sendMessage("/tpateam đang là placeholder. Tích hợp hệ thống team nếu cần.");
        return true;
    }
}
