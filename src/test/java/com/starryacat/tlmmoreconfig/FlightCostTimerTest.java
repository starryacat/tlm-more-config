package com.starryacat.tlmmoreconfig;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlightCostTimerTest {
    @Test
    void chargesAtTheConfiguredIntervalAndRestartsTheInterval() {
        FlightCostTimer timer = new FlightCostTimer();

        assertFalse(timer.advance(3));
        assertFalse(timer.advance(3));
        assertTrue(timer.advance(3));
        assertFalse(timer.advance(3));
    }

    @Test
    void resetStartsAFullIntervalAgain() {
        FlightCostTimer timer = new FlightCostTimer();

        assertFalse(timer.advance(2));
        timer.reset();
        assertFalse(timer.advance(2));
        assertTrue(timer.advance(2));
    }
}
