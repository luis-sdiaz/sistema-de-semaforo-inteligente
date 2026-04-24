package com.trafficlight.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import com.trafficlight.context.TrafficLight;
import com.trafficlight.state.impl.EmergencyState;

public class TrafficLightGUI extends JFrame {
    private final TrafficLight trafficLight;
    private final LightPanel lightPanel;
    private final JLabel stateLabel;
    private final Timer emergencyTimer;

    public TrafficLightGUI() {
        super("Smart Traffic Light System");
        this.trafficLight = new TrafficLight();
        this.lightPanel = new LightPanel(trafficLight);

        this.stateLabel = new JLabel("State: " + trafficLight.getState().getName());
        this.stateLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        this.stateLabel.setForeground(new Color(30, 30, 30));

        setLayout(new BorderLayout(10, 10));
        add(buildHeader(), BorderLayout.NORTH);
        add(lightPanel, BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        this.emergencyTimer = new Timer(500, e -> {
            if (trafficLight.getState() instanceof EmergencyState) {
                trafficLight.nextState();
                updateStateLabel();
                lightPanel.repaint();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(360, 560));
        setLocationRelativeTo(null);

        refreshUI();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));

        JLabel title = new JLabel("Smart Traffic Light System");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(20, 20, 20));

        header.add(title, BorderLayout.WEST);
        header.add(stateLabel, BorderLayout.EAST);
        return header;
    }

    private JPanel buildFooter() {
        JPanel controlPanel = new JPanel(new GridLayout(1, 2, 12, 12));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JButton nextButton = createButton("Next State", new Color(33, 150, 243));
        JButton emergencyButton = createButton("Emergency Mode", new Color(244, 67, 54));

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

        return controlPanel;
    }

    private JButton createButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setMargin(new Insets(10, 14, 10, 14));
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setEnabled(true);
        return button;
    }

    private void refreshUI() {
        updateStateLabel();
        lightPanel.repaint();
        updateEmergencyTimer();
    }

    private void updateStateLabel() {
        stateLabel.setText("State: " + trafficLight.getState().getName());
    }

    private void updateEmergencyTimer() {
        boolean isEmergency = trafficLight.getState() instanceof EmergencyState;
        if (isEmergency && !emergencyTimer.isRunning()) {
            emergencyTimer.start();
        } else if (!isEmergency && emergencyTimer.isRunning()) {
            emergencyTimer.stop();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            TrafficLightGUI gui = new TrafficLightGUI();
            gui.setVisible(true);
        });
    }

    private static class LightPanel extends JPanel {
        private final TrafficLight trafficLight;

        public LightPanel(TrafficLight trafficLight) {
            this.trafficLight = trafficLight;
            setPreferredSize(new Dimension(240, 420));
            setBackground(new Color(20, 20, 20));
            setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int panelWidth = getWidth();

            int housingWidth = 180;
            int housingHeight = 380;
            int housingX = (panelWidth - housingWidth) / 2;
            int housingY = 10;

            g2.setColor(new Color(30, 30, 30));
            g2.fillRoundRect(housingX, housingY, housingWidth, housingHeight, 24, 24);

            int diameter = 80;
            int x = housingX + (housingWidth - diameter) / 2;
            int yRed = housingY + 20;
            int yYellow = housingY + 140;
            int yGreen = housingY + 260;

            g2.setColor(trafficLight.getState().getRedColor());
            g2.fillOval(x, yRed, diameter, diameter);

            g2.setColor(trafficLight.getState().getYellowColor());
            g2.fillOval(x, yYellow, diameter, diameter);

            g2.setColor(trafficLight.getState().getGreenColor());
            g2.fillOval(x, yGreen, diameter, diameter);

            g2.dispose();
        }
    }
}