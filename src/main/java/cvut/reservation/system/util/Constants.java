package cvut.reservation.system.util;


import cvut.reservation.system.enums.Position;

public final class Constants {

    /**
     * Default user role.
     */
    public static final Position DEFAULT_POSITION = Position.USER;

    private Constants() {
        throw new AssertionError();
    }
}
