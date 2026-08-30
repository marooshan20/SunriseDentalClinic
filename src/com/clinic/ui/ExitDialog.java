package com.clinic.ui;

import javax.swing.*;
import java.awt.*;

public class ExitDialog extends JDialog {

    private boolean confirmed = false;

    public ExitDialog(JFrame parent) {
        super(parent, "Exit Confirmation", true);
        initUI();
    }

    private void initUI() {
        setUndecorated(true);
        setSize(400, 230);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(248, 250, 255),
                        0, getHeight(), new Color(240, 245, 252)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 225), 2),
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 4, 0);

        JLabel titleLabel = new JLabel("Exit System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(30, 60, 114));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, gbc);

       
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        JLabel msgLabel = new JLabel("Are you sure you want to exit the application?");
        msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        msgLabel.setForeground(new Color(80, 100, 130));
        msgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(msgLabel, gbc);

        
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 15, 10, 15);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);

        
        JButton yesButton = new JButton("Yes");
        yesButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        yesButton.setForeground(Color.WHITE);
        yesButton.setBackground(new Color(180, 60, 60));
        yesButton.setFocusPainted(false);
        yesButton.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        yesButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        yesButton.setOpaque(true);
        yesButton.setBorderPainted(false);

        yesButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                yesButton.setBackground(new Color(200, 70, 70));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                yesButton.setBackground(new Color(180, 60, 60));
            }
        });

        yesButton.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        
        JButton noButton = new JButton("No");
        noButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        noButton.setForeground(new Color(120, 140, 170));
        noButton.setBackground(new Color(245, 245, 250));
        noButton.setFocusPainted(false);
        noButton.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        noButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        noButton.setOpaque(true);
        noButton.setBorderPainted(false);

        noButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                noButton.setBackground(new Color(235, 235, 245));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                noButton.setBackground(new Color(245, 245, 250));
            }
        });

        noButton.addActionListener(e -> dispose());

        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public static boolean showExitConfirmation(JFrame parent) {
        ExitDialog dialog = new ExitDialog(parent);
        dialog.setVisible(true);
        return dialog.isConfirmed();
    }
}