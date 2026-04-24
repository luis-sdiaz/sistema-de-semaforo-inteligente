package com.trafficlight.state.impl;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.TrafficLightState;

/**
 * Concrete state: RED
 */
public class RedLightState implements TrafficLightState {
    @Override
    public String getName() {
        return "RED";
    }

    @Override
    public Color getRedColor() {
        return Color.RED;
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
        // Transition to the next state (Green)
        trafficLight.setState(new GreenLightState());
    }

    @Override
    public void toggleEmergency(TrafficLight trafficLight) {
        // Enter emergency, preserving this as previous state
        trafficLight.setState(new EmergencyState(this));
    }
}
