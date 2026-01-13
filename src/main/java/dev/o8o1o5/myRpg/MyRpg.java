package dev.o8o1o5.myRpg;

import dev.o8o1o5.myRpg.core.db.MongoManager;
import dev.o8o1o5.myRpg.core.player.PlayerConnectionListener;
import dev.o8o1o5.myRpg.core.player.PlayerManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class MyRpg extends JavaPlugin {
    private static MyRpg instace;

    private PlayerManager playerManager;
    private MongoManager mongoManager;

    private MyRpg() {

    }

    public static MyRpg getInstance() {
        if (instace == null) {
            synchronized (MyRpg.class) {
                instace = new MyRpg();
            }
        }

        return instace;
    }

    @Override
    public void onEnable() {
        // Manager 초기화
        this.playerManager = new PlayerManager();
        this.mongoManager = new MongoManager();
        
        // Listener 초기화
        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(playerManager), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    public MongoManager getMongoManager() {
        return mongoManager;
    }
}
