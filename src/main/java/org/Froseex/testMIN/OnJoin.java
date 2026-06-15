package org.Froseex.testMIN;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.HashMap;
import java.util.UUID;

public class OnJoin implements Listener {
    HashMap<UUID, Long> cooldowns = new HashMap<>();



    @EventHandler
    public void onJoinP (PlayerJoinEvent event) {
        long ms = System.currentTimeMillis();
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
            if (cooldowns.containsKey(uuid) && cooldowns.get(uuid) >= ms) {
                long tm = (cooldowns.get(uuid) - ms) /1000;
                if (tm == 0) tm = 1;
                player.kickPlayer("Ты был кикнут великим маркузяном подожди ещё" + tm + "секунд");


        } else {
                cooldowns.put(uuid, ms + 5000);
            }


    }
}
