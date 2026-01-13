package dev.o8o1o5.myRpg.core.db;

import dev.o8o1o5.myRpg.core.player.RpgPlayer;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface StorageInterface {
    /**
     * 플레이어가 접속했을 때 데이터를 불러옵니다
     */
    CompletableFuture<RpgPlayer> loadPlayer(UUID uuid);

    /**
     * 플레이어 데이터를 db에 저장합니다.
     * 성능을 위해 비동기(Async)로 실행되는 것을 전제로 합니다.
     */
    void savePlayer(RpgPlayer player);

    /**
     * 특정 플레이어의 데이터가 db에 존재하는지 확인합니다.
     */
    CompletableFuture<Boolean> hasPlayer(UUID uuid);

    /**
     * 서버 종료 시 db를 안전하게 닫습니다.
     */
    void shutdown();
}
