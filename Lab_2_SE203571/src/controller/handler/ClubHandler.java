package controller.handler;

import controller.manager.ClubManager;
import java.util.List;
import model.Club;
import util.ClubsInputter;
import util.Inputter;
import view.View;

public class ClubHandler {

    // ─────────────── Feature 1: List all clubs ───────────────
    public void listAllClubs(ClubManager clubManager, View view) {
        System.out.println("--- List of All Clubs ---");
        view.showAllClubs(clubManager.getClubs());
    }

    // ─────────────── Feature 2: Add a new club ───────────────
    public void addClub(ClubManager clubManager, ClubsInputter clubInput, Inputter input, View view) {
        System.out.println("--- Add a New Club ---");
        String id = clubInput.inputClubId("Club ID (e.g., CL-0013): ");
        if (clubManager.clubExists(id)) {
            view.showError("This club ID already exists!");
            return;
        }
        String name = input.inputNonEmpty("Club Name: ");
        String sponsor = input.inputNonEmpty("Sponsor Brand: ");
        double budget = clubInput.inputBudget("Budget (million EUR): ");

        Club c = new Club(id, name, sponsor, budget);
        if (clubManager.addClub(c)) {
            view.showSuccess("Club added successfully!");
        } else {
            view.showError("Failed to add club!");
        }
    }

    // ─────────────── Feature 3: Search for a club by ID ───────────────
    public void searchClubById(ClubManager clubManager, ClubsInputter clubInput, View view) {
        System.out.println("--- Search Club by ID ---");
        String id = clubInput.inputClubId("Enter Club ID: ");
        Club c = clubManager.searchById(id);
        if (c == null) {
            view.showError("This club does not exist!");
        } else {
            view.showClubInfo(c);
        }
    }

    // ─────────────── Feature 4: Update a club by ID ───────────────
    public void updateClub(ClubManager clubManager, ClubsInputter clubInput, Inputter input, View view) {
        System.out.println("--- Update Club By ID ---");
        String id = clubInput.inputClubId("Enter Club ID to update: ");
        Club existing = clubManager.searchById(id);
        if (existing == null) {
            view.showError("This club does not exist!");
            return;
        }
        view.showClubInfo(existing);
        System.out.println("(Press Enter to keep current value for each field)");

        String newName = input.inputUpdateNonEmpty("Club Name");
        String newSponsor = input.inputUpdateNonEmpty("Sponsor Brand");
        String newBudget = clubInput.inputUpdateBudget("Budget (million EUR)");

        boolean updated = clubManager.updateClubInfo(id, newName, newSponsor, newBudget);
        if (updated) {
            view.showSuccess("Club updated successfully!");
            view.showClubInfo(clubManager.searchById(id));
        } else {
            System.out.println("No changes made.");
        }
    }

    // ─────────────── Feature 5: List clubs with budget ≤ input ───────────────
    public void filterClubsByBudget(ClubManager clubManager, ClubsInputter clubInput, View view) {
        System.out.println("--- Filter Clubs by Budget ---");
        double maxBudget = clubInput.inputBudgetForFilter("Enter maximum budget (million EUR): ");
        List<Club> result = clubManager.filterByBudget(maxBudget);
        if (result.isEmpty()) {
            System.out.println("No clubs found with budget ≤ " + maxBudget + " M EUR.");
        } else {
            System.out.println("Clubs with budget ≤ " + maxBudget + " M EUR:");
            view.showAllClubs(result);
        }
    }
}
