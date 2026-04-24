package com.trafficlight.state.impl;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.TrafficLightState;

/**
 * Emergency state. This is a special state that preserves the previous state.
 * Behavior: pressing "Next State" restores the previous non-emergency state (returns to normal).
 * If you want flashing behavior, add a Swing Timer in the UI that periodically calls repaint()
 * or call a method to toggle an internal flag; kept minimal here to satisfy the "Next restores" rule.
 */
public class EmergencyState implements TrafficLightState {
    private final TrafficLightState previousState;
    private boolean redOn;

    public EmergencyState(TrafficLightState previousState) {
        this.previousState = previousState;
        this.redOn = true;
    }

    @Override
    public String getName() {
        return "EMERGENCY";
    }

    @Override
    public Color getRedColor() {
        return redOn ? Color.RED : Color.DARK_GRAY;
    }

    @Override
    public Color getYellowColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public Color getGreenColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public void next(TrafficLight trafficLight) {
        // When "Next State" is pressed in EMERGENCY, restore the previous (normal) state.
        trafficLight.setState(previousState);
    }

    @Override
    public void toggleEmergency(TrafficLight trafficLight) {
        // Restore previous (non-emergency) state when toggleEmergency called again.
        trafficLight.setState(previousState);
    }
}

