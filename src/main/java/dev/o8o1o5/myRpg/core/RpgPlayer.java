package dev.o8o1o5.myRpg.core;

import java.util.UUID;

public class RpgPlayer {

    private final UUID uniqueId;

    public RpgPlayer(UUID uniqueId) {
        this.uniqueId = uniqueId;
    }

    public UUID getUniqueId() {
        return uniqueId;
    }
}
