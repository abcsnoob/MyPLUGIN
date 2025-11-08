package com.abcsnoob.mc.safetpa.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.abcsnoob.mc.safetpa.utils.TpaManager;
import com.abcsnoob.mc.safetpa.data.TpaRequest;
import com.abcsnoob.mc.safetpa.utils.TrapDetector;
import com.abcsnoob.mc.safetpa.utils.RTPUtil;
import com.abcsnoob.mc.safetpa.utils.StatsManager;
import com.abcsnoob.mc.safetpa.utils.ConfigManager;
import com.abcsnoob.mc.safetpa.utils.LangManager;
import com.abcsnoob.mc.safetpa.AbcsSafeTPA;
import org.bukkit.Bukkit;
import java.util.HashMap;

/*
 * CommandTPAAccept
 * - /tpaaccept
 * - Kiểm tra request, isSafeLocation, teleport requester gần target (2 block), áp dụng bảo vệ, kiểm tra lại & auto-RTP nếu trap
 * - Nếu phát hiện trap do target gây ra -> tăng stat trapper
 */
public class CommandTPAAccept implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Chỉ người chơi mới dùng được lệnh này.");
            return true;
        }
        Player target = (Player) sender;
        if (!TpaManager.hasRequest(target.getUniqueId())) {
            target.sendMessage(LangManager.get("messages.no_requests"));
            return true;
        }
        TpaRequest r = TpaManager.getRequestFor(target.getUniqueId());
        Player requester = Bukkit.getPlayer(r.getRequester());
        if (requester == null) {
            target.sendMessage("Người gửi không online.");
            TpaManager.removeRequest(target.getUniqueId());
            return true;
        }

        // Kiểm tra vùng an toàn trước khi teleport (nếu không safe -> từ chối)
        if (!TrapDetector.isSafe(target.getLocation())) {
            target.sendMessage("Vị trí của bạn không an toàn! Hủy TPA.");
            TpaManager.removeRequest(target.getUniqueId());
            return true;
        }

        // Teleport requester đến gần target (cách +2 block trên X axis)
        requester.teleport(target.getLocation().clone().add(2,0,0));

        HashMap<String, String> targetMap = new HashMap<>();
        targetMap.put("sender", requester.getName());
        target.sendMessage(LangManager.format("messages.tpa_accept", targetMap));

        HashMap<String, String> senderMap = new HashMap<>();
        senderMap.put("target", target.getName());
        requester.sendMessage(LangManager.format("messages.tpa_sent", senderMap).replace("Đã gửi", "Đã được dịch chuyển tới"));

        // Bảo vệ sau TP (áp dụng protect seconds) - (Lưu ý: cần thêm logic lưu ProtectState)
        int protect = ConfigManager.getProtectSeconds();
        // TODO: Thêm logic lưu trạng thái bảo vệ vào PlayerStateManager

        // Sau teleport: kiểm tra trap sau 2s và auto-RTP nếu cần
        Bukkit.getScheduler().runTaskLater(AbcsSafeTPA.getInstance(), () -> {
            if (!TrapDetector.isSafe(requester.getLocation())) {
                requester.sendMessage(LangManager.get("messages.trap_detected"));
                // Nếu auto rtp bật thì rtp requester và tăng stat của target (bẫy)
                if (ConfigManager.isAutoRtp()) {
                    boolean ok = RTPUtil.safeRTP(
                        requester, 
                        ConfigManager.getInt("settings.rtp_attempts", 20), 
                        ConfigManager.getInt("settings.rtp_range", 5000)
                    );
                    if (ok) {
                        requester.sendMessage(LangManager.get("messages.rtp_success"));
                    } else {
                        requester.sendMessage("Không tìm thấy vị trí RTP an toàn.");
                    }
                    // Tăng số lần trapper cho target
                    StatsManager.addTrapCount(target.getUniqueId());
                }
            }
        }, 40L); // 2s later (20 ticks = 1s)

        TpaManager.removeRequest(target.getUniqueId());
        return true;
    }
}
