package util;

public interface ClubsValid {

    String CLUB_ID_PATTERN = "^CL-\\d{4}$";

    public static boolean isValidClubId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        return id.trim().matches(CLUB_ID_PATTERN);
    }

    public static boolean isPositiveAmount(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        try {
            double amount = Double.parseDouble(input.trim());
            return amount > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
