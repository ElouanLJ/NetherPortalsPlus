package fr.elouanlj.netherportalsplus;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * Compatibility shell.
 *
 * This plugin intentionally does not listen to portal or world-change events.
 * Paper handles all Nether portal creation, linking and dimension transfers.
 */
public final class NetherPortalsPlus extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("NetherPortalsPlus enabled in passive mode; vanilla portal handling is untouched.");
    }
}
