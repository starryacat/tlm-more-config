package com.starryacat.tlmmoreconfig;

public final class FlightCostTimer {
    private int elapsedTicks;

    public boolean advance(int intervalTicks) {
        elapsedTicks++;
        if (elapsedTicks >= intervalTicks) {
            elapsedTicks = 0;
            return true;
        }
        return false;
    }

    public void reset() {
        elapsedTicks = 0;
    }
}
