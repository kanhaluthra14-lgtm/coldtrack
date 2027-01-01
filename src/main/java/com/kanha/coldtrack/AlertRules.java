package com.kanha.coldtrack;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

public class AlertRules {

    // how long a zone may stay warm before it counts as a real problem
    static final Duration PROBLEM_AFTER = Duration.ofMinutes(30);

    // how long with no reading before we say we're blind
    static final Duration GAP_AFTER = Duration.ofMinutes(5);

    // readings must be oldest first (that's how ReadingRepository returns them)
    public Status evaluate(Zone zone, List<Reading> readings, Instant now) {

        // STEP 1: no readings, or the newest one is too old → GAP
        if (readings.isEmpty()) {
            return Status.GAP;
        }
        Reading newest = readings.get(readings.size() - 1);
        if (newest.getRecordedAt().isBefore(now.minus(GAP_AFTER))) {   // getRecordedAt() → Reading.java
            return Status.GAP;
        }

        // STEP 2: newest reading is at or below the limit → OK
        if (!isWarm(zone, newest)) {
            return Status.OK;
        }

        // STEP 3: walk backwards to find where the current warm stretch started
        Instant warmSince = newest.getRecordedAt();
        for (int i = readings.size() - 2; i >= 0; i--) {
            Reading r = readings.get(i);
            if (!isWarm(zone, r)) {
                break;                      // a cold reading ends the stretch (the "reset")
            }
            warmSince = r.getRecordedAt();
        }

        // STEP 4: warm for 30+ minutes → PROBLEM, otherwise → WARNING
        Duration warmFor = Duration.between(warmSince, now);
        if (warmFor.compareTo(PROBLEM_AFTER) >= 0) {
            return Status.PROBLEM;
        }
        return Status.WARNING;
    }

    // "warm" means ABOVE the limit, so exactly 4.0 in the fridge is still OK
    private boolean isWarm(Zone zone, Reading reading) {
        return reading.getTemperatureC() > limitFor(zone);         // getTemperatureC() → Reading.java
    }

    // the safe limit for each zone
    private double limitFor(Zone zone) {
        return switch (zone) {
            case FRIDGE -> 4.0;
            case FREEZER -> -18.0;
        };
    }
}