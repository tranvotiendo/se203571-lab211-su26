package file;

import model.Club;
import util.ClubsValid;

public class ClubFile extends AbstractFileIO<Club> {

    private final String FILE_NAME = "clubs.txt";

    @Override
    protected String getFileName() {
        return FILE_NAME;
    }

    @Override
    protected Club dataToObject(String line) {
        String[] parts = line.split(",", 4);
        if (parts.length < 4) {
            return null;
        }

        String id = parts[0].trim();
        String name = parts[1].trim();
        String sponsor = parts[2].trim();
        String budgetStr = parts[3].trim();

        if (!ClubsValid.isValidClubId(id)) {
            return null;
        }
        if (name.isEmpty() || sponsor.isEmpty()) {
            return null;
        }

        try {
            double budget = Double.parseDouble(budgetStr);
            if (budget <= 0) {
                return null;
            }
            return new Club(id, name, sponsor, budget);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    protected String toFileString(Club c) {
        return c.getClubId() + ", " + c.getClubName() + ", " + c.getSponsorBrand() + ", " + c.getBudget();
    }
}
