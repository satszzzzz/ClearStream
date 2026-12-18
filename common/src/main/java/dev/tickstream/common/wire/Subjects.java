package dev.tickstream.common.wire;

public final class Subjects {

    private Subjects() {

    }

    public static String lastToken(String subject) {
        int dot = subject.lastIndexOf('.');
        return dot<0 ? subject : subject.substring(dot + 1);
    }
}
