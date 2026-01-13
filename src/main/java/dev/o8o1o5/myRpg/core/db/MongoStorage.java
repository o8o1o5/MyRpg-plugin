package dev.o8o1o5.myRpg.core.db;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.ReplaceOptions;
import dev.o8o1o5.myRpg.MyRpg;
import dev.o8o1o5.myRpg.core.player.RpgPlayer;
import org.bson.Document;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class MongoStorage implements StorageInterface{
    private final MongoCollection<Document> playerCollection;

    public MongoStorage() {
        this.playerCollection = MyRpg.getInstance().getMongoManager().getCollection("players");
    }

    @Override
    public CompletableFuture<RpgPlayer> loadPlayer(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            Document query = new Document("_id", uuid.toString());
            Document result = playerCollection.find(query).first();

            if (result == null) {
                // 신규 유저라면 기본 데이터를 생성하되 이름은 "Unknown"으로 합니다.
                return new RpgPlayer(uuid, "Unknwon", 0.0);
            }

            // db의 데이터를 RpgPlayer 객체로 역직렬화 합니다.
            return new RpgPlayer(
                    uuid,
                    result.getString("name"),
                    result.getDouble("money")
            );
        });
    }

    @Override
    public void savePlayer(RpgPlayer player) {
        // 저장은 Fire and Forgot 방식의 Async 실행으로 처리합니다.
        CompletableFuture.runAsync(() -> {
            Document doc = new Document("_id", player.getUniqueId().toString())
                    .append("name", player.getName())
                    .append("money", player.getMoney());

            playerCollection.replaceOne(
                    new Document("_id", player.getUniqueId().toString()),
                    doc,
                    new ReplaceOptions().upsert(true)
            );
        });
    }

    @Override
    public void shutdown() {
        // MongoClient 종료 로직
    }

    @Override
    public CompletableFuture<Boolean> hasPlayer(UUID uuid) {
        return CompletableFuture.supplyAsync(() ->
                playerCollection.countDocuments(new Document("_id", uuid.toString())) > 0
        );
    }
}
