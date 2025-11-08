package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.abcsnoob.mc.safetpa.utils.TpaManager;
import com.abcsnoob.mc.safetpa.utils.LangManager;
import org.bukkit.Bukkit;
import com.abcsnoob.mc.safetpa.data.TpaRequest;
import java.util.HashMap;

/*
 * CommandTPADeny
 * - /tpadeny
 */
public class CommandTPADeny implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Chỉ người chơi mới dùng được lệnh này.");
            return true;
        }
        Player p = (Player) sender;
        if (!TpaManager.hasRequest(p.getUniqueId())) {
            p.sendMessage(LangManager.get("messages.no_requests"));
            return true;
        }
        TpaRequest r = TpaManager.getRequestFor(p.getUniqueId());
        Player requester = Bukkit.getPlayer(r.getRequester());

        TpaManager.removeRequest(p.getUniqueId());

        // Thông báo cho người từ chối
        p.sendMessage(LangManager.get("messages.tpa_deny"));

        // Thông báo cho người gửi (requester)
        if (requester != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("sender", p.getName());
            requester.sendMessage(LangManager.format("messages.tpa_deny", map).replace("Bạn đã từ chối", p.getName() + " đã từ chối"));
        }

        return true;
    }
}
