package dev.tickstream.common;

import java.time.Instant;

public class Clock {

    private Clock() {

    }

    public static long epochNanos() {
        Instant now = Instant.now();
        return now.getEpochSecond() * 1_000_000_000L + now.getNano();
    }

    public static long epochMillis() {
        return System.currentTimeMillis();
    }
}
