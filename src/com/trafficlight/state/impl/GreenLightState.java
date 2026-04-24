package com.trafficlight.state.impl;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.TrafficLightState;

/**
 * Concrete state: GREEN
 */
public class GreenLightState implements TrafficLightState {
    @Override
    public String getName() {
        return "GREEN";
    }

    @Override
    public Color getRedColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public Color getYellowColor() {
        return Color.DARK_GRAY;
    }

    @Override
    public Color getGreenColor() {
        return Color.GREEN;
    }

    @Override
    public void next(TrafficLight trafficLight) {
        // Transition to the next state (Yellow)
        trafficLight.setState(new YellowLightState());
    }

    @Override
    public void toggleEmergency(TrafficLight trafficLight) {
        // Enter emergency, preserving this as previous state
        trafficLight.setState(new EmergencyState(this));
    }
}
