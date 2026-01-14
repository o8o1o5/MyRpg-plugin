package dev.o8o1o5.myRpg;

import dev.o8o1o5.myRpg.core.db.MongoManager;
import dev.o8o1o5.myRpg.core.player.PlayerConnectionListener;
import dev.o8o1o5.myRpg.core.player.PlayerManager;
import dev.o8o1o5.myRpg.integration.vault.VaultBridgeImpl;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

public final class MyRpg extends JavaPlugin {
    private static MyRpg instance;

    private PlayerManager playerManager;
    private MongoManager mongoManager;
    private VaultBridgeImpl economyBridge;

    public static MyRpg getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;

        // 1. 설정 파일 로드
        saveDefaultConfig();

        // 2. DB 매니저 초기화 및 연결
        this.mongoManager = new MongoManager(getConfig());
        mongoManager.connect();

        // 3. PlayerManager 초기화 (이때 MongoManager 또는 Storage를 전달해야 함) // ㄴㄴ 구라임
        this.playerManager = new PlayerManager();

        // 4. Vault 경제 등록 (PlayerManager가 생성된 후에 호출!)
        if (!setupEconomy()) {
            getLogger().severe("Vault를 찾을 수 없어 플러그인을 비활성화합니다.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        // 5. 이벤트 리스너 등록
        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(playerManager), this);

        getLogger().info("MyRpg 플러그인이 성공적으로 활성화되었습니다.");
    }

    @Override
    public void onDisable() {
        // 종료 시 온라인 플레이어 데이터 저장 로직이 PlayerManager에 있다면 여기서 호출
        if (mongoManager != null) {
            mongoManager.close();
        }
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }

        // VaultBridgeImpl에 생성해둔 playerManager를 주입합니다.
        this.economyBridge = new VaultBridgeImpl(this.playerManager);

        getServer().getServicesManager().register(
                Economy.class,
                this.economyBridge,
                this,
                ServicePriority.Highest // 다른 경제 플러그인보다 우선권을 갖도록 Highest 권장
        );

        return true;
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    public MongoManager getMongoManager() {
        return mongoManager;
    }
}