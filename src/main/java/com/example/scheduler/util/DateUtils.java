package com.example.scheduler.util;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

/** Date parsing helper */
public final class DateUtils {
    public static final DateTimeFormatter F1 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    public static final DateTimeFormatter F2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private DateUtils() {}

    public static Optional<LocalDateTime> tryParseMultiple(String s) {
        if (s == null) return Optional.empty();
        String t = s.trim();
        try {
            return Optional.of(LocalDateTime.parse(t, F1));
        } catch (DateTimeParseException ignored) {}
        try {
            return Optional.of(LocalDateTime.parse(t, F2));
        } catch (DateTimeParseException ignored) {}
        return Optional.empty();
    }

    public static String format(LocalDateTime dt) {
        return dt.format(F1);
    }

    public static long hoursBetween(LocalDateTime a, LocalDateTime b) {
        return Duration.between(a, b).toHours();
    }
}
