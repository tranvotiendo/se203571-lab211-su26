package util;

import controller.manager.RoleManager;
import model.Role;

public class EmployeesInputter {

    private final Inputter input;

    public EmployeesInputter(Inputter input) {
        this.input = input;
    }

    // ─────────────── Employee ID ───────────────
    public String inputEmployeeId(String prompt) {
        while (true) {
            String tmp = input.getString(prompt).toUpperCase();
            if (EmployeesValid.isValidEmployeeId(tmp)) {
                return tmp;
            }
            System.out.println("Invalid Employee ID!");
        }
    }

    public String inputNameNonEmpty(String prompt) {
        while (true) {
            String tmp = input.getString(prompt);
            if (!tmp.isEmpty()) {
                return tmp;
            }
            System.out.println("This field cannot be empty! Please try again.");
        }
    }

    // ─────────────── Role ───────────────
    public Role inputRole() {
        while (true) {
            String tmp = input.getString("Role: ");
            try {
                int choice = Integer.parseInt(tmp);
                Role role = RoleManager.getRole(choice);
                if (role != null) {
                    return role;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Invalid Role! Please try again.");
        }
    }

    public Role inputUpdateRole() {
        while (true) {
            String tmp = input.getString("Role (Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return null;
            }
            try {
                int choice = Integer.parseInt(tmp);
                Role role = RoleManager.getRole(choice);
                if (role != null) {
                    return role;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Invalid choice! Please try again.");
        }
    }

    // ─────────────── Base Salary ───────────────
    public double inputBaseSalary() {
        while (true) {
            String tmp = input.getString("Base Salary: ");
            if (EmployeesValid.isValidBaseSalary(tmp)) {
                return Double.parseDouble(tmp.trim());
            }
            System.out.println("Base Salary must be a positive number!");
        }
    }

    public double inputUpdateBaseSalary() {
        while (true) {
            String tmp = input.getString("Base Salary (Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return -1;
            }
            if (EmployeesValid.isValidBaseSalary(tmp)) {
                return Double.parseDouble(tmp);
            }
            System.out.println("Base Salary must be a positive number!");
        }
    }

    // ─────────────── Working Days ───────────────
    public int inputWorkingDays() {
        return input.getIntInRange("Working Days (" + EmployeesValid.MIN_WORKING_DAYS + "-"
                + EmployeesValid.MAX_WORKING_DAYS + "): ",
                EmployeesValid.MIN_WORKING_DAYS, EmployeesValid.MAX_WORKING_DAYS);
    }

    public int inputUpdateWorkingDays() {
        while (true) {
            String tmp = input.getString("Working Days (" + EmployeesValid.MIN_WORKING_DAYS + "-"
                    + EmployeesValid.MAX_WORKING_DAYS + ") (Enter to keep old value): ");

            if (tmp.trim().isEmpty()) {
                return -1;
            }

            try {
                int newDays = Integer.parseInt(tmp.trim());

                if (newDays >= EmployeesValid.MIN_WORKING_DAYS
                        && newDays <= EmployeesValid.MAX_WORKING_DAYS) {
                    return newDays;
                }

                System.out.println("Working days must be between "
                        + EmployeesValid.MIN_WORKING_DAYS + " and "
                        + EmployeesValid.MAX_WORKING_DAYS + "!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // ─────────────── Bonus ───────────────
    public double inputBonus() {
        while (true) {
            String tmp = input.getString("Bonus: ");
            if (EmployeesValid.isValidBonus(tmp)) {
                return Double.parseDouble(tmp.trim());
            }
            System.out.println("Bonus must be >= 0!");
        }
    }

    public double inputUpdateBonus() {
        while (true) {
            String tmp = input.getString("Bonus (Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return -1;
            }
            if (EmployeesValid.isValidBonus(tmp)) {
                return Double.parseDouble(tmp);
            }
            System.out.println("Value must be >= 0!");
        }
    }

    // ─────────────── Status ───────────────
    public boolean inputStatus() {
        int choice = input.getIntInRange("Status:\n1. Active\n2. Inactive\nYour choice: ", 1, 2);
        return choice == 1;
    }

    public int inputUpdateStatus() {
        while (true) {
            String tmp = input.getString("Status:\n1. " + EmployeesValid.ACTIVE_STATUS
                    + "\n2. " + EmployeesValid.INACTIVE_STATUS
                    + "\n(Enter to keep old value): ");

            if (tmp.trim().isEmpty()) {
                return -1;
            }

            try {
                int choice = Integer.parseInt(tmp);

                if (choice == 1) {
                    return 1;
                }

                if (choice == 2) {
                    return 2;
                }

                System.out.println("Please enter 1 or 2!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }
}
