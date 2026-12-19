package me.lobi;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class LobbyListener implements Listener {

    private final LobiPlugin plugin;
    private final LobbyScoreboard scoreboard;

    public LobbyListener(LobiPlugin plugin, LobbyScoreboard scoreboard) {
        this.plugin = plugin;
        this.scoreboard = scoreboard;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        Location spawn = plugin.getLobbySpawn();
        if (spawn == null) {
            plugin.getLogger().warning("Lobi dünyası bulunamadı! config.yml -> world ayarını kontrol et.");
            return;
        }
        p.teleport(spawn);
        scoreboard.update(p);
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent e) {
        Location spawn = plugin.getLobbySpawn();
        if (spawn != null) e.setRespawnLocation(spawn);
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent e) {
        scoreboard.update(e.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        scoreboard.remove(e.getPlayer());
    }
}
