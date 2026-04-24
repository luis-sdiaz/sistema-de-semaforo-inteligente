package com.trafficlight.state.impl;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.TrafficLightState;

/**
 * Concrete state: YELLOW
 */
public class YellowLightState implements TrafficLightState {
    @Override
    public String getName() {
        return "YELLOW";
    }

    @Override
    public Color getRedColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public Color getYellowColor() {
        return Color.YELLOW;
    }

    @Override
    public Color getGreenColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public void next(TrafficLight trafficLight) {
        // Transition to the next state (Red)
        trafficLight.setState(new RedLightState());
    }

    @Override
    public void toggleEmergency(TrafficLight trafficLight) {
        // Enter emergency, preserving this as previous state
        trafficLight.setState(new EmergencyState(this));
    }
}
