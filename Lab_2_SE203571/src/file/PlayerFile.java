package file;

import model.Player;
import model.Position;
import util.ClubsValid;
import util.PlayersValid;

public class PlayerFile extends AbstractFileIO<Player> {

    private final String FILE_NAME = "players.txt";
    
    @Override
    protected String getFileName() {
        return FILE_NAME;
    }

    @Override
    protected String toFileString(Player p) {
        return p.getPlayerId() + ", " + p.getClubId() + ", " + p.getPlayerName() + ", " + p.getPosition().getDisplayName() + ", " + p.getShirtNumber();
    }

    @Override
    protected Player dataToObject(String line) {
        String[] parts = line.split(",", 5);
        if (parts.length < 5) {
            return null;
        }

        String id = parts[0].trim();
        String clubId = parts[1].trim();
        String name = parts[2].trim();
        String positionStr = parts[3].trim();
        String shirtStr = parts[4].trim();

        if (!PlayersValid.isValidPlayerId(id)) {
            return null;
        }
        if (!ClubsValid.isValidClubId(clubId)) {
            return null;
        }
        if (name.isEmpty()) {
            return null;
        }

        Position position = Position.convertFromString(positionStr);
        if (position == null) {
            return null;
        }

        try {
            int shirt = Integer.parseInt(shirtStr);
            if (!PlayersValid.isValidShirtNumber(shirt)) {
                return null;
            }
            return new Player(id, clubId, name, position, shirt);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
