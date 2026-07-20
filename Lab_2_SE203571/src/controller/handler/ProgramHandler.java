package controller.handler;

import controller.manager.ClubManager;
import controller.manager.PlayerManager;
import util.Inputter;
import view.View;

public class ProgramHandler {

    // ─────────────── Feature 12: Save data to files ───────────────
    public void saveData(ClubManager clubManager, PlayerManager playerManager, View view) {
        System.out.println("--- Save Data to Files ---");
        clubManager.saveToFile();
        playerManager.saveToFile();

    }

    // ─────────────── Feature 13: Load data from files ───────────────
    public void loadData(ClubManager clubManager, PlayerManager playerManager, View view) {
        System.out.println("--- Load Data from Files ---");
        clubManager.loadFromFile();
        playerManager.loadFromFile();

    }

    // ─────────────── Feature 14: Quit ───────────────
    public void quit(ClubManager clubManager, PlayerManager playerManager, Inputter input, View view) {
        boolean needsSave = clubManager.isModified() || playerManager.isModified();
        if (needsSave) {
            String ans = input.getString("You have unsaved changes. Save before exiting? (Y/N): ");
            if (ans.equalsIgnoreCase("Y")) {
                saveData(clubManager, playerManager, view);
            }
        }
        System.out.println("Thank you for using the EEL Management System. Goodbye!");
        System.exit(0);
    }
}
