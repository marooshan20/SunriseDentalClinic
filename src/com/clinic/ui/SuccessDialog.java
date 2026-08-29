package com.clinic.ui;

import javax.swing.*;
import java.awt.*;

public class SuccessDialog extends JDialog {
    
    private String title;
    private String message;
    private String subtitle;
    
    public SuccessDialog(JFrame parent, String title, String message, String subtitle) {
        super(parent, true);
        this.title = title;
        this.message = message;
        this.subtitle = subtitle;
        initUI();
    }
    
    private void initUI() {
        setUndecorated(true);
        setSize(420, 260);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 255, 255),
                    0, getHeight(), new Color(248, 250, 255)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 225), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        mainPanel.setOpaque(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        
        JLabel iconLabel = new JLabel("", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 60));
        iconLabel.setForeground(new Color(60, 180, 100));
        iconLabel.setText("\u2714"); // Checkmark symbol
        mainPanel.add(iconLabel, gbc);
        
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 6, 4, 6);
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(30, 60, 114));
        mainPanel.add(titleLabel, gbc);
        
        
        gbc.gridy = 2;
        gbc.insets = new Insets(2, 6, 2, 6);
        
        JLabel msgLabel = new JLabel(message, SwingConstants.CENTER);
        msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        msgLabel.setForeground(new Color(60, 80, 110));
        mainPanel.add(msgLabel, gbc);
        
        
        gbc.gridy = 3;
        gbc.insets = new Insets(2, 6, 15, 6);
        
        JLabel subLabel = new JLabel(subtitle, SwingConstants.CENTER);
        subLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        subLabel.setForeground(new Color(140, 160, 190));
        mainPanel.add(subLabel, gbc);
        
        
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 6, 6, 6);
        
        JButton okButton = new JButton("Continue");
        okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        okButton.setForeground(Color.WHITE);
        okButton.setBackground(new Color(60, 100, 177));
        okButton.setFocusPainted(false);
        okButton.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));
        okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        okButton.setOpaque(true);
        okButton.setBorderPainted(false);
        
        okButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                okButton.setBackground(new Color(50, 85, 160));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                okButton.setBackground(new Color(60, 100, 177));
            }
        });
        
        okButton.addActionListener(e -> dispose());
        mainPanel.add(okButton, gbc);
        
        add(mainPanel);
    }
}