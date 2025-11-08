package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.abcsnoob.mc.safetpa.utils.StatsManager;
import com.abcsnoob.mc.safetpa.utils.LangManager;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.HashMap;

/*
 * CommandAiLuanNguoi
 * - /ailuanguoi
 * - Hiện top trapper (người bị report/phát hiện bẫy nhiều nhất)
 */
public class CommandAiLuanNguoi implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        int topN = 10;
        try {
            if (args.length > 0) topN = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            // Bỏ qua, dùng default
        }

        List<Map.Entry<String, Integer>> topTrappers = StatsManager.getTopTrappers(topN);

        HashMap<String, String> headerMap = new HashMap<>();
        headerMap.put("n", String.valueOf(topTrappers.size()));
        sender.sendMessage(LangManager.format("messages.top_trappers_header", headerMap));

        int rank = 1;
        for (Map.Entry<String, Integer> entry : topTrappers) {
            UUID uuid = UUID.fromString(entry.getKey());
            String name = Bukkit.getOfflinePlayer(uuid).getName();
            if (name == null) name = "Unknown Player";

            HashMap<String, String> lineMap = new HashMap<>();
            lineMap.put("rank", String.valueOf(rank++));
            lineMap.put("name", name);
            lineMap.put("count", String.valueOf(entry.getValue()));

            sender.sendMessage(LangManager.format("messages.top_trapper_line", lineMap));
        }

        if (topTrappers.isEmpty()) {
            sender.sendMessage("§eChưa có dữ liệu trapper nào.");
        }

        return true;
    }
}
