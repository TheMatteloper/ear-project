package cvut.reservation.system.enums;

public enum Role {
    ADMIN("ROLE_ADMIN"), USER("ROLE_USER"), ROOM_MANGER("ROLE_ROOM_MANAGER");

    private final String name;

    Role(String name) {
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

