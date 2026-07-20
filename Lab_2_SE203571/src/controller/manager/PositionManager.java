package controller.manager;

import model.Position;

public class PositionManager {

    public static Position getPosition(int choice) {
        switch (choice) {
            case 1:
                return Position.GOALKEEPER;

            case 2:
                return Position.DEFENDER;

            case 3:
                return Position.MIDFIELDER;

            case 4:
                return Position.FORWARD;

            case 5:
                return Position.WINGER;

            default:
                return null;
        }
    }
}
