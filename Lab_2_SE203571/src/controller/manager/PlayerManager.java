package controller.manager;

import file.PlayerFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.Player;
import model.Position;

public class PlayerManager {

    private List<Player> players = new ArrayList<>();
    private boolean isModified = false;

    public PlayerManager() {
        loadFromFile();
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public boolean isModified() {
        return isModified;
    }

    // ─────────────── CRUD ───────────────
    public List<Player> listAllSorted(ClubManager clubManager) {
        List<Player> sorted = new ArrayList<>(players);

        Collections.sort(sorted, new Comparator<Player>() {

            @Override
            public int compare(Player p1, Player p2) {

                String clubName1
                        = clubManager.searchById(p1.getClubId()).getClubName();

                String clubName2
                        = clubManager.searchById(p2.getClubId()).getClubName();

                int result = clubName1.compareToIgnoreCase(clubName2);

                if (result != 0) {
                    return result;
                }

                return p1.getShirtNumber() - p2.getShirtNumber();
            }
        });

        return sorted;
    }

    public List<Player> searchByName(String namePart) {
        List<Player> result = new ArrayList<>();
        if (namePart == null || namePart.trim().isEmpty()) {
            return result;
        }
        for (Player p : players) {
            if (p.getPlayerName().toLowerCase().contains(namePart.toLowerCase().trim())) {
                result.add(p);
            }
        }
        return result;
    }

    public int addPlayer(Player player, ClubManager clubManager) {
        if (player == null) {
            return -1;
        }
        if (searchById(player.getPlayerId()) != null) {
            return 1;
        }
        if (!clubManager.clubExists(player.getClubId())) {
            return 2;
        }
        if (isShirtNumExistInClub(player.getClubId(), player.getShirtNumber(), null)) {
            return 3;
        }
        players.add(player);
        isModified = true;
        return 0;
    }

    public boolean removePlayer(String playerId) {
        Player p = searchById(playerId);
        if (p == null) {
            return false;
        }
        players.remove(p);
        isModified = true;
        return true;
    }

    public int updatePlayerInfo(String playerId, String newName, Position newPosition, String newShirtStr) {
        Player existing = searchById(playerId);
        if (existing == null) {
            return 1;
        }
        boolean changed = false;

        if (newName != null && !newName.trim().isEmpty()) {
            existing.setPlayerName(newName.trim());
            changed = true;
        }
        if (newPosition != null) {
            existing.setPosition(newPosition);
            changed = true;
        }
        if (newShirtStr != null && !newShirtStr.trim().isEmpty()) {
            int newShirt = Integer.parseInt(newShirtStr.trim());
            if (isShirtNumExistInClub(existing.getClubId(), newShirt, playerId)) {
                return 3;
            }
            existing.setShirtNumber(newShirt);
            changed = true;
        }
        if (changed) {
            isModified = true;
        }
        return 0;
    }

    public List<Player> filterByPosition(Position position) {
        List<Player> result = new ArrayList<>();
        for (Player p : players) {
            if (p.getPosition() == position) {
                result.add(p);
            }
        }
        return result;
    }

    public Player searchById(String playerId) {
        if (playerId == null || playerId.trim().isEmpty()) {
            return null;
        }
        for (Player p : players) {
            if (p.getPlayerId().equalsIgnoreCase(playerId.trim())) {
                return p;
            }
        }
        return null;
    }

    // ─────────────── Helper ───────────────
    public boolean isShirtNumExistInClub(String clubId, int shirtNumber, String excludePlayerId) {
        for (Player p : players) {
            if (p.getClubId().equalsIgnoreCase(clubId)
                    && p.getShirtNumber() == shirtNumber
                    && (excludePlayerId == null || !p.getPlayerId().equalsIgnoreCase(excludePlayerId))) {
                return true;
            }
        }
        return false;
    }

    // ─────────────── File I/O ───────────────
    public void saveToFile() {
        PlayerFile fileIO = new PlayerFile();
        boolean flag = fileIO.saveToFile(players);
        if (flag) {
            isModified = false;
        }
    }

    public void loadFromFile() {
        PlayerFile fileIO = new PlayerFile();
        List<Player> loaded = fileIO.readFromFile();
        if (loaded == null) {
            return;
        }
        players.clear();
        players.addAll(loaded);
        isModified = false;
    }
}
