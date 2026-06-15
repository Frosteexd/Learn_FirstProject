package org.Froseex.testMIN;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.UUID;

public class KitStart implements CommandExecutor {
    private TestMIN plugin;
    private final HashMap<UUID, Long> cooldowns = new HashMap<>();
    private final KitReload kitReload;
    public KitStart(TestMIN plugin) {
        this.plugin = plugin;
        this.kitReload = new KitReload(plugin);
    }


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Эту команду может писать только игрок");
            return true;


        }
        int cooldownSeconds = plugin.getConfig().getInt("kit-cooldown", 5);
        long cooldownMs = cooldownSeconds * 1000L;
        Player player = (Player) sender;
        if (args.length == 0) {
            player.sendMessage("Используй команду /kit <start>");
            return true;
        }
        if (args[0].equalsIgnoreCase("start")) {
            if (!cooldowns.containsKey(player.getUniqueId()) || cooldowns.get(player.getUniqueId()) <= System.currentTimeMillis()) {
                ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
                player.getInventory().addItem(sword);
                player.sendMessage("Ваш кит был выдан!");
                cooldowns.put(player.getUniqueId(), System.currentTimeMillis() + cooldownMs);
                return true;

            } else {
                player.sendMessage("Подожди ещё " + (cooldownMs/1000) + " секунды!");
                return true;
            }


        }
        if (args[0].equalsIgnoreCase("reload")) {
            kitReload.onReload(sender);
            return true;

        }


        return true;
    }
}
