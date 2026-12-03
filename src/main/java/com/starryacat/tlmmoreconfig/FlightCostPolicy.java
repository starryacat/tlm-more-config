package com.starryacat.tlmmoreconfig;

public final class FlightCostPolicy {
    private FlightCostPolicy() {
    }

    public static boolean canPay(FlightCostMode mode, int amount, int hunger, int favorability, int experienceLevels) {
        if (amount < 1) {
            return false;
        }

        return switch (mode) {
            case HUNGER -> hunger >= amount;
            case FAVORABILITY -> favorability >= amount;
            case EXPERIENCE_LEVEL -> experienceLevels >= amount;
        };
    }
}
