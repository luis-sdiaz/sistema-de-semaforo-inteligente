package com.trafficlight.state.impl;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.TrafficLightState;

/**
 * Emergency state: preserves previous state and toggles redOn on next() for blinking.
 * toggleEmergency(...) restores the previous state.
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
        // Toggle flashing red (used by GUI Timer to blink)
        redOn = !redOn;
    }

    @Override
    public void toggleEmergency(TrafficLight trafficLight) {
        // Restore previous (non-emergency) state
        trafficLight.setState(previousState);
    }
}