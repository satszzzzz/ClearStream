package dev.tickstream.common;
import java.util.Arrays;
import java.util.List;
public final class Env {
    private Env() {
    }
    public static String str(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value.trim();
    }
    public static long lng(String name, long fallback) {
        String value = str(name, null);
        return value == null ? fallback : Long.parseLong(value);
    }
    public static int integer(String name, int fallback) {
        String value = str(name, null);
        return value == null ? fallback : Integer.parseInt(value);
    }
    public static double dbl(String name, double fallback) {
        String value = str(name, null);
        return value == null ? fallback : Double.parseDouble(value);
    }

    public static List<String> list(String name, String fallback) {
        return Arrays.stream(str(name, fallback).split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }
}