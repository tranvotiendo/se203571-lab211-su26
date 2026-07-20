package view;

import java.util.List;
import model.Club;
import model.Player;

public class View {

    private static final String MENU_DIVIDER
            = "========================================";
    private static final String CLUB_HEADER
            = String.format("%-10s | %-30s | %-15s | %s", "Club ID", "Club Name", "Sponsor Brand", "Budget (M EUR)");
    private static final String LIST_DIVIDER
            = "-------------------------------------------------------------------------------";
    private static final String PLAYER_HEADER
            = String.format("%-9s| %-10s | %-25s | %-12s | %s", "PlayerID", "Club ID", "Player Name", "Position", "Shirt No");
    private static final String SHOW_INFO_DIVIDER
            = "-----------------------------------------------------\n";

    public void showMenu() {
        System.out.println("\n" + MENU_DIVIDER);
        System.out.println("     European Elite League Management");
        System.out.println(MENU_DIVIDER);
        System.out.println("  1. List all clubs");
        System.out.println("  2. Add a new club");
        System.out.println("  3. Search for a club by ID");
        System.out.println("  4. Update a club by ID");
        System.out.println("  5. List clubs with budget ≤ value");
        System.out.println("  6. List all players");
        System.out.println("  7. Search players by partial name");
        System.out.println("  8. Add a new player");
        System.out.println("  9. Remove a player by ID");
        System.out.println(" 10. Update a player by ID");
        System.out.println(" 11. List players by position");
        System.out.println(" 12. Save data to files");
        System.out.println(" 13. Load data from files");
        System.out.println(" 14. Quit");
        System.out.println(MENU_DIVIDER);
        System.out.print("Your choice: ");
    }

    public void showAllClubs(List<Club> clubs) {
        if (clubs == null || clubs.isEmpty()) {
            System.out.println("No clubs found.");
            return;
        }
        System.out.println("\n" + LIST_DIVIDER);
        System.out.println(CLUB_HEADER);
        System.out.println(LIST_DIVIDER);
        for (Club c : clubs) {
            System.out.println(c);
        }
        System.out.println(LIST_DIVIDER);
        System.out.println("Total: " + clubs.size() + " club(s).");
    }

    public void showClubInfo(Club c) {
        System.out.printf(
                SHOW_INFO_DIVIDER
                + "Club ID      : %s\n"
                + "Club Name    : %s\n"
                + "Sponsor Brand: %s\n"
                + "Budget       : %,.1f M EUR\n"
                + SHOW_INFO_DIVIDER,
                c.getClubId(), c.getClubName(), c.getSponsorBrand(), c.getBudget());
    }

    public void showAllPlayers(List<Player> players) {
        if (players == null || players.isEmpty()) {
            System.out.println("No players found.");
            return;
        }
        System.out.println("\n" + LIST_DIVIDER);
        System.out.println(PLAYER_HEADER);
        System.out.println(LIST_DIVIDER);
        for (Player p : players) {
            System.out.println(p);
        }
        System.out.println(LIST_DIVIDER);
        System.out.println("  Total: " + players.size() + " player(s).");
    }

    public void showPlayerInfo(Player p) {
        System.out.printf(
                SHOW_INFO_DIVIDER
                + "Player ID    : %s\n"
                + "Club ID      : %s\n"
                + "Player Name  : %s\n"
                + "Position     : %s\n"
                + "Shirt Number : %d\n"
                + SHOW_INFO_DIVIDER,
                p.getPlayerId(), p.getClubId(), p.getPlayerName(), p.getPosition().getDisplayName(), p.getShirtNumber());
    }

    public void showPositionChoice() {
        System.out.println("1. Goalkeeper");
        System.out.println("2. Defender");
        System.out.println("3. Midfielder");
        System.out.println("4. Forward");
        System.out.println("5. Winger");
    }

    // ─────────────── Messages ───────────────
    public void showSuccess(String msg) {
        System.out.println("[SUCCESS] " + msg);
    }

    public void showError(String msg) {
        System.out.println("[ERROR] " + msg);
    }

}
