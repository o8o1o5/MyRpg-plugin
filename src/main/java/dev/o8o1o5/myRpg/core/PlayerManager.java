package dev.o8o1o5.myRpg.core;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerManager {

    private final Map<UUID, RpgPlayer> rpgPlayers = new HashMap<>();

    public void addPlayer(Player player) {
        rpgPlayers.put(player.getUniqueId(), new RpgPlayer(player.getUniqueId()));
    }

    public void removePlayer(Player player) {
        rpgPlayers.remove(player.getUniqueId());
    }

    public RpgPlayer getRpgPlayer(Player player) {
        return rpgPlayers.get(player.getUniqueId());
    }

    public RpgPlayer getRpgPlayer(UUID uuid) {
        return rpgPlayers.get(uuid);
    }

    public Map<UUID, RpgPlayer> getRpgPlayersMap() {
        return rpgPlayers;
    }
}
