package cvut.reservation.system.enums;

public enum Position {
    ADMIN("POZCIE_ADMIN"), USER("POZCIE_USER");

    private final String name;

    Position(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }
}

