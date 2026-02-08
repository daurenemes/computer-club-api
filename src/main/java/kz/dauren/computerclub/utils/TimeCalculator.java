package kz.dauren.computerclub.utils;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeCalculator {

    private static final double PRICE_PER_MINUTE = 33.33;

    private TimeCalculator() {
    }

    public static double calculateCost(LocalDateTime start, LocalDateTime end) {

        if (start == null || end == null) {
            return 0;
        }

        long minutes = Duration.between(start, end).toMinutes();
        return Math.max(1, minutes) * PRICE_PER_MINUTE;
    }
}