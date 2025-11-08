package com.abcsnoob.mc.safetpa;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import com.abcsnoob.mc.safetpa.commands.*;
import com.abcsnoob.mc.safetpa.events.*;
import com.abcsnoob.mc.safetpa.utils.*;

public class AbcsSafeTPA extends JavaPlugin {

    private static AbcsSafeTPA instance;

    @Override
    public void onEnable() {
        instance = this;
        // Tải config & lang
        saveDefaultConfig();
        LangManager.load(getDataFolder());
        ConfigManager.load(this);

        // Đăng ký command
        getCommand("tpa").setExecutor(new CommandTPA());
        getCommand("tpaaccept").setExecutor(new CommandTPAAccept());
        getCommand("tpadeny").setExecutor(new CommandTPADeny());
        getCommand("tpacheck").setExecutor(new CommandTPACheck());
        getCommand("tpateam").setExecutor(new CommandTPATeam());
        getCommand("tpacfg").setExecutor(new CommandTPACfg());
        getCommand("abcstpasafeconfig").setExecutor(new CommandAdminConfig());
        getCommand("ailuanguoi").setExecutor(new CommandAiLuanNguoi());

        // Đăng ký listener
        getServer().getPluginManager().registerEvents(new PlayerMoveListener(), this);
        getServer().getPluginManager().registerEvents(new DamageProtectListener(), this);

        // Load stats
        StatsManager.load(new java.io.File(getDataFolder(), ConfigManager.getStatsFile()));

        getLogger().info("✅ SafeTPA enabled");
    }

    @Override
    public void onDisable() {
        // Lưu stats khi tắt plugin
        StatsManager.save(new java.io.File(getDataFolder(), ConfigManager.getStatsFile()));
        getLogger().info("⛔ SafeTPA disabled");
    }

    public static AbcsSafeTPA getInstance() {
        return instance;
    }
}
