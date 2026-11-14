package net.vulcandev.vulcanapi;

import net.vulcandev.vulcanapi.event.VulcanEventManager;
import net.vulcandev.vulcanapi.opaque.OpaqueAPI;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginDisableEvent;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class OwnerReleaseListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPluginDisable(PluginDisableEvent event) {
        if ("Opaque".equals(event.getPlugin().getName())) OpaqueAPI.cleanup();
        OpaqueAPI.release(event.getPlugin());
        if (event.getPlugin() != VulcanAPI.getInstance()) {
            VulcanEventManager.getInstance().unregisterLoadedBy(event.getPlugin().getClass().getClassLoader());
        }
    }
}
