package util;

public interface EmployeesValid {

    String EMPLOYEE_ID_PATTERN = "^E\\d{3}$";
    int MIN_WORKING_DAYS = 0;
    int MAX_WORKING_DAYS = 26;
    String ACTIVE_STATUS = "Active";
    String INACTIVE_STATUS = "Inactive";

    static boolean isValidEmployeeId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        return id.trim().matches(EMPLOYEE_ID_PATTERN);
    }

    static boolean isValidWorkingDays(int days) {
        return days >= MIN_WORKING_DAYS && days <= MAX_WORKING_DAYS;
    }

    static boolean isValidBaseSalary(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(input.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    static boolean isValidBonus(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(input.trim()) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
