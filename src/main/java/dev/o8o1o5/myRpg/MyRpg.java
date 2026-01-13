package dev.o8o1o5.myRpg;

import dev.o8o1o5.myRpg.core.PlayerConnectionListener;
import dev.o8o1o5.myRpg.core.PlayerManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class MyRpg extends JavaPlugin {

    private PlayerManager playerManager;

    @Override
    public void onEnable() {
        // RpgPlayer
        this.playerManager = new PlayerManager();
        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(playerManager), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }
}
