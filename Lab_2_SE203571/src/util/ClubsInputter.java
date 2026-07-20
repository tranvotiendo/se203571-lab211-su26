package util;

public class ClubsInputter {

    private final Inputter input;

    public ClubsInputter(Inputter input) {
        this.input = input;
    }

    public String inputClubId(String prompt) {
        while (true) {
            String tmp = input.getString(prompt).toUpperCase();
            if (ClubsValid.isValidClubId(tmp)) {
                return tmp;
            }
            System.out.println("Invalid Club ID format! Must be CL-xxxx (e.g., CL-0001).");
        }
    }

    public double inputBudget(String prompt) {
        while (true) {
            String tmp = input.getString(prompt);
            if (ClubsValid.isPositiveAmount(tmp)) {
                return Double.parseDouble(tmp);
            }
            System.out.println("Budget must be a positive number!");
        }
    }

    public double inputBudgetForFilter(String prompt) {
        return inputBudget(prompt);
    }

    public String inputUpdateBudget(String fieldName) {
        while (true) {
            String tmp = input.getString(fieldName + " (Enter to keep old value): ");
            if (tmp.isEmpty()) {
                return "";
            }
            if (ClubsValid.isPositiveAmount(tmp)) {
                return tmp;
            }
            System.out.println("Budget must be a positive number!");
        }
    }
}
