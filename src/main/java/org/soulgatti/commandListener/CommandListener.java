package org.soulgatti.commandListener;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class CommandListener extends JavaPlugin {
    private CWriter cWriter;
    @Override
    public void onEnable() {
        // 初始化 CWriter
        this.cWriter = new CWriter(this);
        // 注册监听器时传入当前插件实例
        getServer().getPluginManager().registerEvents(new CListener(this), this);

    }
    public CWriter getCWriter(){
        return cWriter;
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
