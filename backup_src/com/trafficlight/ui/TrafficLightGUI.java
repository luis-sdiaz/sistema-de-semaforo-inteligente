package com.trafficlight.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import com.trafficlight.context.TrafficLight;

/**
 * Simple Swing GUI for the Smart Traffic Light System.
 * Shows three circles and two buttons: Next State and Emergency Mode.
 */
public class TrafficLightGUI extends JFrame {
    private final TrafficLight trafficLight;
    private final LightPanel lightPanel;
    private final JLabel stateLabel;

    public TrafficLightGUI() {
        super("Smart Traffic Light System");
        this.trafficLight = new TrafficLight();
        this.lightPanel = new LightPanel(trafficLight);
        this.stateLabel = new JLabel("State: " + trafficLight.getState().getName());

        setLayout(new BorderLayout());
        add(lightPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JButton nextButton = new JButton("Next State");
        JButton emergencyButton = new JButton("Emergency Mode");

        nextButton.addActionListener(e -> {
            trafficLight.nextState();
            refreshUI();
        });

        emergencyButton.addActionListener(e -> {
            trafficLight.toggleEmergency();
            refreshUI();
        });

        controlPanel.add(nextButton);
        controlPanel.add(emergencyButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(stateLabel, BorderLayout.WEST);
        bottomPanel.add(controlPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(300, 500));
        setLocationRelativeTo(null);
    }

    private void refreshUI() {
        stateLabel.setText("State: " + trafficLight.getState().getName());
        lightPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrafficLightGUI gui = new TrafficLightGUI();
            gui.setVisible(true);
        });
    }

    private static class LightPanel extends JPanel {
        private final TrafficLight trafficLight;

        public LightPanel(TrafficLight trafficLight) {
            this.trafficLight = trafficLight;
            setPreferredSize(new Dimension(200, 400));
            setBackground(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int diameter = 80;
            int x = (getWidth() - diameter) / 2;
            int yRed = 40;
            int yYellow = 150;
            int yGreen = 260;

            g.setColor(trafficLight.getState().getRedColor());
            g.fillOval(x, yRed, diameter, diameter);

            g.setColor(trafficLight.getState().getYellowColor());
            g.fillOval(x, yYellow, diameter, diameter);

            g.setColor(trafficLight.getState().getGreenColor());
            g.fillOval(x, yGreen, diameter, diameter);
        }
    }
}
