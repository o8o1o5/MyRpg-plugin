package dev.o8o1o5.myRpg.integration.vault;

import dev.o8o1o5.myRpg.core.player.PlayerManager;
import dev.o8o1o5.myRpg.core.player.RpgPlayer;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.OfflinePlayer;

import java.util.Collections;
import java.util.List;

public class VaultBridgeImpl implements Economy {

    private final PlayerManager playerManager;

    public VaultBridgeImpl(PlayerManager playerManager) {
        this.playerManager = playerManager;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getName() {
        return "MyRpg Economy";
    }

    @Override
    public boolean hasBankSupport() {
        return false;
    }

    @Override
    public int fractionalDigits() {
        return 2;
    }

    @Override
    public String format(double amount) {
        return String.format("%.2f H", amount);
    }

    @Override
    public String currencyNamePlural() {
        return "H";
    }

    @Override
    public String currencyNameSingular() {
        return "H";
    }

    // --- 계좌 확인 로직 ---

    @Override
    public boolean hasAccount(OfflinePlayer player) {
        // PlayerManager에 데이터가 로드되어 있다면 계좌가 있는 것으로 간주
        return playerManager.getRpgPlayer(player.getUniqueId()) != null;
    }

    @Override
    public double getBalance(OfflinePlayer player) {
        RpgPlayer rpgPlayer = playerManager.getRpgPlayer(player.getUniqueId());
        return (rpgPlayer != null) ? rpgPlayer.getMoney() : 0.0;
    }

    @Override
    public boolean has(OfflinePlayer player, double amount) {
        return getBalance(player) >= amount;
    }

    // --- 출금(Withdraw) 로직 ---

    @Override
    public EconomyResponse withdrawPlayer(OfflinePlayer player, double amount) {
        if (amount < 0) {
            return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative amount.");
        }

        RpgPlayer rpgPlayer = playerManager.getRpgPlayer(player.getUniqueId());
        if (rpgPlayer == null) {
            return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Player data not loaded.");
        }

        if (rpgPlayer.withdrawMoney(amount)) {
            return new EconomyResponse(amount, rpgPlayer.getMoney(), EconomyResponse.ResponseType.SUCCESS, null);
        } else {
            return new EconomyResponse(0, rpgPlayer.getMoney(), EconomyResponse.ResponseType.FAILURE, "Insufficient funds.");
        }
    }

    // --- 입금(Deposit) 로직 ---

    @Override
    public EconomyResponse depositPlayer(OfflinePlayer player, double amount) {
        if (amount < 0) {
            return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative amount.");
        }

        RpgPlayer rpgPlayer = playerManager.getRpgPlayer(player.getUniqueId());
        if (rpgPlayer == null) {
            return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Player data not loaded.");
        }

        rpgPlayer.addMoney(amount);
        return new EconomyResponse(amount, rpgPlayer.getMoney(), EconomyResponse.ResponseType.SUCCESS, null);
    }

    // --- 계좌 생성 로직 ---

    @Override
    public boolean createPlayerAccount(OfflinePlayer player) {
        // 우리 시스템은 Join 시 자동으로 데이터를 생성/로드하므로 true 반환
        return true;
    }

    // --- 미지원/Deprecated 메서드들 (생략 및 기본값 처리) ---

    @Override public boolean hasAccount(String playerName) { return false; }
    @Override public boolean hasAccount(String playerName, String worldName) { return false; }
    @Override public boolean hasAccount(OfflinePlayer player, String worldName) { return hasAccount(player); }
    @Override public double getBalance(String playerName) { return 0; }
    @Override public double getBalance(String playerName, String world) { return 0; }
    @Override public double getBalance(OfflinePlayer player, String world) { return getBalance(player); }
    @Override public boolean has(String playerName, double amount) { return false; }
    @Override public boolean has(String playerName, String worldName, double amount) { return false; }
    @Override public boolean has(OfflinePlayer player, String worldName, double amount) { return has(player, amount); }
    @Override public EconomyResponse withdrawPlayer(String playerName, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Use OfflinePlayer"); }
    @Override public EconomyResponse withdrawPlayer(String playerName, String worldName, double amount) { return withdrawPlayer(playerName, amount); }
    @Override public EconomyResponse withdrawPlayer(OfflinePlayer player, String worldName, double amount) { return withdrawPlayer(player, amount); }
    @Override public EconomyResponse depositPlayer(String playerName, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.FAILURE, "Use OfflinePlayer"); }
    @Override public EconomyResponse depositPlayer(String playerName, String worldName, double amount) { return depositPlayer(playerName, amount); }
    @Override public EconomyResponse depositPlayer(OfflinePlayer player, String worldName, double amount) { return depositPlayer(player, amount); }
    @Override public boolean createPlayerAccount(String playerName) { return false; }
    @Override public boolean createPlayerAccount(String playerName, String worldName) { return false; }
    @Override public boolean createPlayerAccount(OfflinePlayer player, String worldName) { return createPlayerAccount(player); }

    // Bank 기능 미지원
    @Override public EconomyResponse createBank(String name, String player) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse createBank(String name, OfflinePlayer player) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse deleteBank(String name) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse bankBalance(String name) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse bankHas(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse bankWithdraw(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse bankDeposit(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse isBankOwner(String name, String playerName) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse isBankOwner(String name, OfflinePlayer player) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse isBankMember(String name, String playerName) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public EconomyResponse isBankMember(String name, OfflinePlayer player) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "No Bank Support"); }
    @Override public List<String> getBanks() { return Collections.emptyList(); }
}