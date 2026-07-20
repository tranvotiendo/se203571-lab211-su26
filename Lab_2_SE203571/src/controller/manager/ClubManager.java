package controller.manager;

import file.ClubFile;
import java.util.ArrayList;
import java.util.List;
import model.Club;

public class ClubManager {

    private List<Club> clubs = new ArrayList<>();
    private boolean isModified = false;

    public ClubManager() {
        loadFromFile();
    }

    public List<Club> getClubs() {
        return new ArrayList<>(clubs);
    }

    public boolean isModified() {
        return isModified;
    }

    public List<Club> listAll() {
        return new ArrayList<>(clubs);
    }

    public boolean addClub(Club club) {
        if (club == null) {
            return false;
        }
        if (searchById(club.getClubId()) != null) {
            return false;
        }
        clubs.add(club);
        isModified = true;
        return true;
    }

    public Club searchById(String clubId) {
        if (clubId == null || clubId.trim().isEmpty()) {
            return null;
        }
        for (Club c : clubs) {
            if (c.getClubId().equalsIgnoreCase(clubId.trim())) {
                return c;
            }
        }
        return null;
    }

    public boolean updateClubInfo(String clubId, String newName, String newSponsor, String newBudgetStr) {
        Club existing = searchById(clubId);
        if (existing == null) {
            return false;
        }
        boolean changed = false;

        if (newName != null && !newName.trim().isEmpty()) {
            existing.setClubName(newName.trim());
            changed = true;
        }
        if (newSponsor != null && !newSponsor.trim().isEmpty()) {
            existing.setSponsorBrand(newSponsor.trim());
            changed = true;
        }
        if (newBudgetStr != null && !newBudgetStr.trim().isEmpty()) {
            existing.setBudget(Double.parseDouble(newBudgetStr.trim()));
            changed = true;
        }
        if (changed) {
            isModified = true;
        }
        return changed;
    }

    public List<Club> filterByBudget(double maxBudget) {
        List<Club> result = new ArrayList<>();
        for (Club c : clubs) {
            if (c.getBudget() <= maxBudget) {
                result.add(c);
            }
        }
        return result;
    }

    public boolean clubExists(String clubId) {
        return searchById(clubId) != null;
    }

    // ─────────────── File I/O ───────────────
    public void saveToFile() {
        ClubFile fileIO = new ClubFile();
        boolean flag = fileIO.saveToFile(clubs);
        if (flag) {
            isModified = false;
        }
    }

    public void loadFromFile() {
        ClubFile fileIO = new ClubFile();
        List<Club> loaded = fileIO.readFromFile();
        if (loaded == null) {
            return;
        }
        clubs.clear();
        clubs.addAll(loaded);
        isModified = false;
    }

}
