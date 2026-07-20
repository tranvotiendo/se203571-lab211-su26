package model;

public enum Position {
    GOALKEEPER("Goalkeeper"),
    DEFENDER("Defender"),
    MIDFIELDER("Midfielder"),
    FORWARD("Forward"),
    WINGER("Winger");

    private final String positionName;

    Position(String positionName) {
        this.positionName = positionName;
    }

    public String getDisplayName() {
        return positionName;
    }

    public static Position convertFromString(String text) {
        for (Position p : values()) {
            if (p.positionName.equalsIgnoreCase(text.trim())) {
                return p;
            }
        }
        return null;
    }
}