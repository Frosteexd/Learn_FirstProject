package org.Froseex.testMIN;

import com.mojang.brigadier.Message;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;

public final class TestMIN extends JavaPlugin implements Listener {
    private final HashMap<UUID, Long> lastMessage = new HashMap<>();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("Plugin enabled");
        this.getCommand("kit").setExecutor(new KitStart(this));
        if (!getDataFolder().exists()) {
            getDataFolder().mkdir();
        }
        saveResource("config.yml", false);
        getServer().getPluginManager().registerEvents(new OnJoin(), this);

    }





    }









