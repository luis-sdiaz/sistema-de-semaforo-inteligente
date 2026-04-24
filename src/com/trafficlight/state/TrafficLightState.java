package com.trafficlight.state;

import java.awt.Color;
import com.trafficlight.context.TrafficLight;

public interface TrafficLightState {
    String getName();
    Color getRedColor();
    Color getYellowColor();
    Color getGreenColor();
    void next(TrafficLight trafficLight);
    void toggleEmergency(TrafficLight trafficLight);
}

