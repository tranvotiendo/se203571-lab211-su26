package model;

public enum Role {
    DEVELOPER("Developer"),
    TESTER("Tester"),
    MANAGER("Manager"),
    HR("HR");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Role convertFromString(String text) {
        if (text == null) {
            return null;
        }
        for (Role r : values()) {
            if (r.displayName.equalsIgnoreCase(text.trim())) {
                return r;
            }
        }
        return null;
    }
}
