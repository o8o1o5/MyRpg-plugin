package dev.o8o1o5.myRpg.core.player;

import java.util.UUID;

public class RpgPlayer {

    private final UUID uniqueId;
    private String name;
    private double money;

    public RpgPlayer(UUID uniqueId, String name, Double money) {
        this.uniqueId = uniqueId;
        this.name = name;
        this.money = money;
    }

    public UUID getUniqueId() {
        return uniqueId;
    }

    public String getName() {
        return name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public void addMoney(double amount) {
        this.money += amount;
    }

    public boolean withdrawMoney(double amount) {
        if (this.money >= amount) {
            this.money -= amount;
            return true;
        }
        return false;
    }
}
