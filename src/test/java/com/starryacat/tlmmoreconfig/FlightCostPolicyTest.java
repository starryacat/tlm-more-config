package com.starryacat.tlmmoreconfig;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlightCostPolicyTest {
    @Test
    void hungerCostUsesTheRidersFoodPoints() {
        assertTrue(FlightCostPolicy.canPay(FlightCostMode.HUNGER, 3, 3, 0, 0));
        assertFalse(FlightCostPolicy.canPay(FlightCostMode.HUNGER, 4, 3, 100, 100));
    }

    @Test
    void favorabilityCostUsesTheMaidFavorability() {
        assertTrue(FlightCostPolicy.canPay(FlightCostMode.FAVORABILITY, 20, 0, 20, 0));
        assertFalse(FlightCostPolicy.canPay(FlightCostMode.FAVORABILITY, 21, 20, 20, 100));
    }

    @Test
    void experienceCostUsesWholeRiderLevels() {
        assertTrue(FlightCostPolicy.canPay(FlightCostMode.EXPERIENCE_LEVEL, 2, 0, 0, 2));
        assertFalse(FlightCostPolicy.canPay(FlightCostMode.EXPERIENCE_LEVEL, 3, 20, 500, 2));
    }

    @Test
    void nonPositiveCostsAreRejected() {
        assertFalse(FlightCostPolicy.canPay(FlightCostMode.HUNGER, 0, 20, 500, 100));
    }
}
