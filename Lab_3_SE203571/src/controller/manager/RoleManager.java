package controller.manager;

import model.Role;

public class RoleManager {

    public static Role getRole(int choice) {
        switch (choice) {
            case 1:
                return Role.DEVELOPER;
            case 2:
                return Role.TESTER;
            case 3:
                return Role.MANAGER;
            case 4:
                return Role.HR;
            default:
                return null;
        }
    }
}
