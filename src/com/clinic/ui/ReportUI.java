package com.clinic.ui;

import javax.swing.*;
import java.awt.*;

public class ReportUI extends JFrame {

    public ReportUI() {
        initUI();
    }

    private void initUI() {
        setTitle("Sunrise Dental Clinic - Reports");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);

        
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(245, 250, 250),
                        0, getHeight(), new Color(220, 240, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 8, 0);

        JPanel topLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(0, 128, 128));
                g2d.setStroke(new BasicStroke(4));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        topLine.setOpaque(false);
        topLine.setPreferredSize(new Dimension(120, 12));
        mainPanel.add(topLine, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 4, 0);
        JLabel titleLabel = new JLabel("CLINIC REPORTS");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(0, 100, 100));
        mainPanel.add(titleLabel, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        JLabel subLabel = new JLabel("Summary of clinic statistics and revenue");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subLabel.setForeground(new Color(80, 140, 140));
        mainPanel.add(subLabel, gbc);

        
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(12, 12, 12, 12);

        
        gbc.gridx = 0;
        JPanel card1 = createStatCard("Total Patients", "1,247", new Color(0, 128, 128));
        mainPanel.add(card1, gbc);

        gbc.gridx = 1;
        JPanel card2 = createStatCard("Today's Appointments", "8", new Color(0, 150, 150));
        mainPanel.add(card2, gbc);

        gbc.gridx = 2;
        JPanel card3 = createStatCard("Weekly Appointments", "42", new Color(0, 170, 170));
        mainPanel.add(card3, gbc);

        
        gbc.gridy = 4;
        gbc.gridx = 0;
        JPanel card4 = createStatCard("Today's Revenue", "LKR 72,000", new Color(0, 180, 180));
        mainPanel.add(card4, gbc);

        gbc.gridx = 1;
        JPanel card5 = createStatCard("Weekly Revenue", "LKR 385,000", new Color(0, 190, 190));
        mainPanel.add(card5, gbc);

        gbc.gridx = 2;
        JPanel card6 = createStatCard("Monthly Revenue", "LKR 1,520,000", new Color(0, 200, 200));
        mainPanel.add(card6, gbc);

        
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(25, 0, 0, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(0, 128, 128));
        closeButton.setFocusPainted(false);
        closeButton.setBorder(BorderFactory.createEmptyBorder(14, 50, 14, 50));
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setOpaque(true);
        closeButton.setBorderPainted(false);

        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeButton.setBackground(new Color(0, 150, 150));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeButton.setBackground(new Color(0, 128, 128));
            }
        });

        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(closeButton);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 220), 2),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));
        card.setPreferredSize(new Dimension(200, 110));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        titleLabel.setForeground(new Color(80, 120, 120));
        card.add(titleLabel, gbc);

        gbc.gridy = 1;
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(color);
        card.add(valueLabel, gbc);

        return card;
    }
}