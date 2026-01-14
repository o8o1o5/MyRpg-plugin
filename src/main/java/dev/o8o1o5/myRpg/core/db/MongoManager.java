package dev.o8o1o5.myRpg.core.db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import dev.o8o1o5.myRpg.MyRpg;
import org.bson.Document;
import org.bukkit.configuration.file.FileConfiguration;

public class MongoManager {
    private MongoClient mongoClient;
    private MongoDatabase database;
    private final FileConfiguration config;

    public MongoManager(FileConfiguration config) {
        this.config = config;
    }

    public void connect() {
        String uri = config.getString("mongo.uri", "mongodb://localhost:27017");
        String databaseName = config.getString("mongo.database", "MyRpg_server");


        try {
            mongoClient = MongoClients.create(uri);

            database = mongoClient.getDatabase(databaseName);

            MyRpg.getInstance().getLogger().info("MongoDB 연결 성공!");
        } catch (Exception e) {
            MyRpg.getInstance().getLogger().severe("MongoDB 연결 실패: " + e.getMessage());
        }
    }

    public MongoCollection<Document> getCollection(String name) {
        return database.getCollection(name);
    }

    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
