package net.Wekston.wElytra.Events;

import com.destroystokyo.paper.event.player.PlayerElytraBoostEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityToggleGlideEvent;

import static net.Wekston.wElytra.WElytra.*;

public class EventsListener implements Listener {

    //FIREWORK
    @EventHandler
    public void onElytraBoost(PlayerElytraBoostEvent event) {
        Player player = event.getPlayer();
        String world = player.getWorld().getName();
        if (!ENABLED_FIREWORK) {
            if (list_world.contains(world)) {
                event.setCancelled(true);
            }
        }
    }

    //ELYTRA
    @EventHandler
    public void onElytraUse(EntityToggleGlideEvent event) {
        if (!ENABLED_ELYTRA) {
            if (event.getEntity() instanceof Player player && event.isGliding()) {
                String world = player.getWorld().getName();
                if (list_world.contains(world)) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
