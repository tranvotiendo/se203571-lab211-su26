package util;

import controller.manager.PositionManager;
import model.Position;

public class PlayersInputter {

    private final Inputter input;

    public PlayersInputter(Inputter input) {
        this.input = input;
    }

    public String inputPlayerId(String prompt) {
        while (true) {
            String tmp = input.getString(prompt).toUpperCase();
            if (PlayersValid.isValidPlayerId(tmp)) {
                return tmp;
            }
            System.out.println("Invalid Player ID format! Must be Pxxxx (e.g., P0001).");
        }
    }

    public Position inputPosition(String prompt) {
        while (true) {
            int choice = input.getMenuChoice(prompt);
            Position position = PositionManager.getPosition(choice);
            if (position != null) {
                return position;
            }

            System.out.println("Invalid choice! Please choose 1-5.");
        }
    }

    public Position inputUpdatePosition() {
        while (true) {
            String tmp = input.getString("Position (1-5, Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return null;
            }
            try {
                int choice = Integer.parseInt(tmp);
                Position position = PositionManager.getPosition(choice);
                if (position != null) {
                    return position;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Please choose 1-5.");
            }

        }
    }

    public int inputShirtNumber(String prompt) {
        while (true) {
            String tmp = input.getString(prompt);
            try {
                int num = Integer.parseInt(tmp);
                if (PlayersValid.isValidShirtNumber(num)) {
                    return num;
                }
                System.out.println("Shirt number must be between 1 and 99!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    public String inputUpdateShirtNumber(String fieldName) {
        while (true) {
            String tmp = input.getString(fieldName + " (Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return "";
            }
            try {
                int num = Integer.parseInt(tmp);
                if (PlayersValid.isValidShirtNumber(num)) {
                    return tmp;
                }
                System.out.println("Shirt number must be between 1 and 99!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }
}
