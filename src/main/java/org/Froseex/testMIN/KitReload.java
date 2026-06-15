package org.Froseex.testMIN;


import org.bukkit.command.CommandSender;

public class KitReload {
    private final TestMIN plugin;
    public KitReload(TestMIN plugin) {

        this.plugin = plugin;

    }
    public void onReload(CommandSender sender) {
        plugin.reloadConfig();
        sender.sendMessage("Плагин перезагружен");

    }



    }

