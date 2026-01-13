package dev.o8o1o5.myRpg.core.db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import dev.o8o1o5.myRpg.MyRpg;
import org.bson.Document;

public class MongoManager {
    private MongoClient mongoClient;
    private MongoDatabase database;

    public void connect() {
        String uri = "mongodb://localhost:27017";

        try {
            mongoClient = MongoClients.create(uri);

            database = mongoClient.getDatabase("MyRpg_server");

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
