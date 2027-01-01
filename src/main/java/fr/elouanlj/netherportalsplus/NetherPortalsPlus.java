package fr.elouanlj.netherportalsplus;

import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NetherPortalsPlus extends JavaPlugin implements Listener {

    private int searchRadius;
    private int creationRadius;
    private int postTravelCooldown;
    private boolean allowPortalCreation;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadSettings();
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NetherPortalsPlus enabled.");
    }

    private void loadSettings() {
        searchRadius = clamp(getConfig().getInt("portal-search-radius", 128), 0, 2048);
        creationRadius = clamp(getConfig().getInt("portal-creation-radius", 16), 0, 256);
        postTravelCooldown = clamp(getConfig().getInt("post-travel-cooldown-ticks", 0), 0, 12000);
        allowPortalCreation = getConfig().getBoolean("allow-portal-creation", true);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (event.getCause() != org.bukkit.event.player.PlayerTeleportEvent.TeleportCause.NETHER_PORTAL) {
            return;
        }

        if (!isOverworldNetherPair(event.getFrom().getWorld(), event.getTo().getWorld())) {
            return;
        }

        event.setSearchRadius(searchRadius);
        event.setCreationRadius(creationRadius);
        event.setCanCreatePortal(allowPortalCreation);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityPortal(EntityPortalEvent event) {
        if (!isOverworldNetherPair(event.getFrom().getWorld(), event.getTo().getWorld())) {
            return;
        }

        event.setSearchRadius(searchRadius);
        event.setCreationRadius(creationRadius);
        event.setCanCreatePortal(allowPortalCreation);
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
