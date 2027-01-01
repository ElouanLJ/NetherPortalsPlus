package fr.elouanlj.netherportalsplus;

import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Keeps vanilla Paper portal travel untouched.
 *
 * Portal search, portal creation and dimension changes are deliberately left
 * to Paper so this plugin cannot interfere with the client's respawn sequence.
 */
public final class NetherPortalsPlus extends JavaPlugin implements Listener {

    private int postTravelCooldown;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        postTravelCooldown = clamp(
                getConfig().getInt("post-travel-cooldown-ticks", 0), 0, 12000
        );
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NetherPortalsPlus enabled; vanilla portal travel is preserved.");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerChangedWorld(PlayerChangedWorldEvent event) {
        World from = event.getFrom();
        World to = event.getPlayer().getWorld();

        if (!isOverworldNetherPair(from, to)) {
            return;
        }

        Entity player = event.getPlayer();
        player.setPortalCooldown(postTravelCooldown);
    }

    private boolean isOverworldNetherPair(World first, World second) {
        if (first == null || second == null || first.equals(second)) {
            return false;
        }

        World.Environment a = first.getEnvironment();
        World.Environment b = second.getEnvironment();

        return (a == World.Environment.NORMAL && b == World.Environment.NETHER)
                || (a == World.Environment.NETHER && b == World.Environment.NORMAL);
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
