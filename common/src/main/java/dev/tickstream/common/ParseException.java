package dev.tickstream.common;

public final class ParseException extends RuntimeException {
    public static final ParseException INSTANCE = new ParseException();

    private ParseException() {
        super("malformed message", null, false, false);
    }
}
