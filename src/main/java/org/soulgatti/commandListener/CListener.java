package org.soulgatti.commandListener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.io.IOException;
import java.net.http.WebSocket;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CListener implements Listener {
    private final CommandListener plugin;

    // 构造函数：接收插件主类实例，用于获取 CWriter
    public CListener(CommandListener plugin) {
        this.plugin = plugin;
    }

    //监听器
    @EventHandler
    public void onCommandUsing(PlayerCommandPreprocessEvent event) throws IOException {
        //监听

        Player player = event.getPlayer();
        String command = event.getMessage();

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String time = now.format(dateTimeFormatter);
        System.out.println("<Info>" + "[" + time + "]" + player.getName() + "使用了" + command);
        //执行书写
        try {
            plugin.getCWriter().logPlayerUsingCommand(player, command, time);
        } catch (Exception e) {
            plugin.getLogger().severe("记录命令日志失败：" + e.getMessage());
        }
    }
}
