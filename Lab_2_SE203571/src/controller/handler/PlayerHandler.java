package controller.handler;

import controller.manager.ClubManager;
import controller.manager.PlayerManager;
import java.util.List;
import model.Player;
import model.Position;
import util.ClubsInputter;
import util.Inputter;
import util.PlayersInputter;
import view.View;

public class PlayerHandler {
    
    // ─────────────── Feature 6: List all players sorted ───────────────
    public void listAllPlayers(PlayerManager playerManager, ClubManager clubManager, View view) {
        System.out.println("--- List of All Players (sorted by Club Name, then Shirt Number) ---");
        List<Player> sorted = playerManager.listAllSorted(clubManager);
        view.showAllPlayers(sorted);
    }

    // ─────────────── Feature 7: Search players by partial name ───────────────
    public void searchPlayersByName(PlayerManager playerManager, Inputter input, View view) {
        System.out.println("--- Search Players by Name ---");
        String partial = input.getString("Enter partial player name: ");
        List<Player> result = playerManager.searchByName(partial);
        if (result.isEmpty()) {
            System.out.println("No players found matching \"" + partial + "\".");
        } else {
            System.out.println("Players matching \"" + partial + "\":");
            view.showAllPlayers(result);
        }
    }

    // ─────────────── Feature 8: Add a new player ───────────────
    public void addPlayer(PlayerManager playerManager, ClubManager clubManager, 
            PlayersInputter playerInput, ClubsInputter clubInput, Inputter input, View view) {
        System.out.println("--- Add a New Player ---");

        System.out.println("Available clubs:");
        view.showAllClubs(clubManager.getClubs());

        String playerId = playerInput.inputPlayerId("Player ID (e.g., P0016): ");
        if (playerManager.searchById(playerId) != null) {
            view.showError("This player ID already exists!");
            return;
        }

        String clubId;
        while (true) {
            clubId = clubInput.inputClubId("Club ID (must exist): ");
            if (clubManager.clubExists(clubId)) {
                break;
            }
            view.showError("This club does not exist! Please enter an existing Club ID.");
        }

        String playerName = input.inputNonEmpty("Player Name: ");
        view.showPositionChoice();
        Position position = playerInput.inputPosition("");

        int shirtNumber;
        while (true) {
            shirtNumber = playerInput.inputShirtNumber("Shirt Number (1-99): ");
            if (!playerManager.isShirtNumExistInClub(clubId, shirtNumber, null)) {
                break;
            }
            view.showError("This shirt number already exists in this club!");
        }

        Player p = new Player(playerId, clubId, playerName, position, shirtNumber);
        int result = playerManager.addPlayer(p, clubManager);
        if (result == 0) {
            view.showSuccess("Player added successfully!");
        } else {
            view.showError("Failed to add player!");
        }
    }

    // ─────────────── Feature 9: Remove a player ───────────────
    public void removePlayer(PlayerManager playerManager, PlayersInputter playerInput, 
            Inputter input, View view) {
        System.out.println("--- Remove a Player ---");
        String id = playerInput.inputPlayerId("Enter Player ID to remove: ");
        Player p = playerManager.searchById(id);
        if (p == null) {
            view.showError("This player does not exist!");
            return;
        }
        view.showPlayerInfo(p);
        String confirm = input.getString("Confirm removal? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            if (playerManager.removePlayer(id)) {
                view.showSuccess("Player removed successfully!");
            } else {
                view.showError("Failed to remove player!");
            }
        } else {
            System.out.println("Removal cancelled.");
        }
    }

    // ─────────────── Feature 10: Update a player ──────────────
    public void updatePlayer(PlayerManager playerManager, PlayersInputter playerInput, Inputter input, View view) {
        System.out.println("--- Update Player ---");
        String id = playerInput.inputPlayerId("Enter Player ID to update: ");
        Player existing = playerManager.searchById(id);
        if (existing == null) {
            view.showError("This player does not exist!");
            return;
        }
        view.showPlayerInfo(existing);
        System.out.println("(Press Enter to keep current value for each field)");

        String newName = input.inputUpdateNonEmpty("Player Name");
        view.showPositionChoice();
        Position newPosition = playerInput.inputUpdatePosition();

        String newShirt = "";
        while (true) {
            newShirt = playerInput.inputUpdateShirtNumber("Shirt Number (1-99)");
            if (newShirt.isEmpty()) {
                break;
            }
            int shirtNum = Integer.parseInt(newShirt);
            if (!playerManager.isShirtNumExistInClub(existing.getClubId(), shirtNum, id)) {
                break;
            }
            view.showError("This shirt number already exists in this club!");
        }

        int result = playerManager.updatePlayerInfo(id, newName, newPosition, newShirt);
        switch (result) {
            case 3:
                view.showError("This shirt number already exists in this club!");
                break;
            case 1:
                view.showError("This player does not exist!");
                break;
            default:
                view.showSuccess("Player updated successfully!");
                view.showPlayerInfo(playerManager.searchById(id));
                break;
        }
    }

    // ─────────────── Feature 11: List players by position ───────────────
    public void listPlayersByPosition(PlayerManager playerManager, PlayersInputter playerInput, View view) {
        System.out.println("--- List Players by Position ---");
        view.showPositionChoice();
        Position position = playerInput.inputPosition("Enter position: ");
        List<Player> result = playerManager.filterByPosition(position);
        if (result.isEmpty()) {
            System.out.println("No players found with position: " + position);
        } else {
            System.out.println("Players with position \"" + position + "\":");
            view.showAllPlayers(result);
        }
    }
}
