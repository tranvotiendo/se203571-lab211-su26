package util;

public interface PlayersValid {

    String PLAYER_ID_PATTERN = "^P\\d{4}$";
    String SHIRT_NUMBER_PATTERN = "^([1-9]|[1-9][0-9])$";
    int MIN_SHIRT = 1;
    int MAX_SHIRT = 99;

    public static boolean isValidPlayerId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        return id.trim().matches(PLAYER_ID_PATTERN);
    }

    public static boolean isValidShirtNumber(int number) {
        return number >= MIN_SHIRT && number <= MAX_SHIRT;
    }

}
