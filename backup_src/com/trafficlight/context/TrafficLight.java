package com.trafficlight.context;

import com.trafficlight.state.TrafficLightState;
import com.trafficlight.state.impl.RedLightState;

/**
 * Context class for the traffic light.
 */
public class TrafficLight {
    private TrafficLightState state;

    public TrafficLight() {
        this.state = new RedLightState();
    }

    public TrafficLightState getState() {
        return state;
    }

    public void setState(TrafficLightState state) {
        this.state = state;
    }

    public void nextState() {
        state.next(this);
    }

    public void toggleEmergency() {
        state.toggleEmergency(this);
    }
}
