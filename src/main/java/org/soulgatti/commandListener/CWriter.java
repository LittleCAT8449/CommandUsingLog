package org.soulgatti.commandListener;

import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CWriter {
    private final JavaPlugin plugin;
    //初始化
    public CWriter(JavaPlugin plugin) {
        this.plugin = plugin;
        ensureDirectoryExists();
    }

    //创建文件
    private void ensureDirectoryExists() {
        File dataFolder = plugin.getDataFolder();
        if (!dataFolder.exists()) {
            if (!dataFolder.mkdirs()) {
                plugin.getLogger().severe("无法创建插件数据目录: " + dataFolder.getAbsolutePath());
            }
        }
    }

    // 书写函数
    public void logPlayerUsingCommand(Player player, String command, String time) throws IOException {
        File file = new File(plugin.getDataFolder(), "PlayerUsingCommands.txt");

        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.println("[" + time + "] " + player.getName() + " 使用了命令: " + command);
        } catch (IOException e) {
            plugin.getLogger().warning("记录命令日志失败: " + e.getMessage() +
                    "，文件路径: " + file.getAbsolutePath());
            throw e;
        }
    }
}
