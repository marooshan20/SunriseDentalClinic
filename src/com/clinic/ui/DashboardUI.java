package com.clinic.ui;

import com.clinic.model.User;
import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    
    private User loggedInUser;
    
    public DashboardUI(User user) {
        this.loggedInUser = user;
        initUI();
    }
    
    private void initUI() {
        setTitle("Sunrise Dental Clinic - Dashboard");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel(new BorderLayout()) {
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
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        
        // ===== HEADER =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Sunrise Dental Clinic");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(30, 60, 114));
        titlePanel.add(titleLabel);
        
        JLabel dashLabel = new JLabel("|  Dashboard");
        dashLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        dashLabel.setForeground(new Color(140, 160, 190));
        titlePanel.add(dashLabel);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setOpaque(false);
        
        JLabel nameLabel = new JLabel(loggedInUser.getFullName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(30, 60, 114));
        userPanel.add(nameLabel);
        
        JLabel roleLabel = new JLabel(loggedInUser.getRole().toUpperCase());
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        roleLabel.setForeground(new Color(100, 120, 160));
        userPanel.add(roleLabel);
        
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutBtn.setForeground(new Color(180, 60, 60));
        logoutBtn.setBackground(new Color(248, 250, 255));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 220), 1));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.setOpaque(true);
        
        logoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutBtn.setBackground(new Color(240, 240, 250));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutBtn.setBackground(new Color(248, 250, 255));
            }
        });
        
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(DashboardUI.this,
                "Are you sure you want to logout?", "Logout",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                DashboardUI.this.dispose();
                new LoginUI().setVisible(true);
            }
        });
        
        userPanel.add(logoutBtn);
        headerPanel.add(userPanel, BorderLayout.EAST);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // ===== DECORATIVE LINE =====
        JPanel linePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(200, 215, 235));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawLine(0, 10, getWidth(), 10);
            }
        };
        linePanel.setOpaque(false);
        linePanel.setPreferredSize(new Dimension(0, 20));
        mainPanel.add(linePanel, BorderLayout.CENTER);
        
        // ===== WELCOME =====
        JPanel welcomePanel = new JPanel(new GridBagLayout());
        welcomePanel.setOpaque(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        JLabel welcomeLabel = new JLabel("Welcome, " + loggedInUser.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcomeLabel.setForeground(new Color(30, 60, 114));
        welcomePanel.add(welcomeLabel, gbc);
        
        gbc.gridy = 1;
        JLabel roleWelcomeLabel = new JLabel("Logged in as " + loggedInUser.getRole().toUpperCase());
        roleWelcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        roleWelcomeLabel.setForeground(new Color(100, 120, 160));
        welcomePanel.add(roleWelcomeLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(20, 8, 15, 8);
        JLabel instructionLabel = new JLabel("Select an option below");
        instructionLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        instructionLabel.setForeground(new Color(160, 175, 200));
        welcomePanel.add(instructionLabel, gbc);
        
        // ===== FEATURE BUTTONS =====
        gbc.gridy = 3;
        gbc.insets = new Insets(15, 8, 8, 8);
        gbc.gridwidth = 2;
        
        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 25, 20));
        gridPanel.setOpaque(false);
        
        // Button 1: Register Appointment - NOW WORKING!
        JButton appointmentBtn = createButton("Register Appointment", "Schedule new appointment", new Color(58, 123, 213));
        appointmentBtn.addActionListener(e -> {
            new AppointmentUI().setVisible(true);
        });
        gridPanel.add(appointmentBtn);
        
        // Button 2: Find Appointment
        JButton findBtn = createButton("Find Appointment", "Search by appointment number", new Color(91, 155, 213));
        findBtn.addActionListener(e -> {
            SuccessDialog dialog = new SuccessDialog(
                DashboardUI.this,
                "Coming Soon",
                "Find Appointment",
                "This feature is under development"
            );
            dialog.setVisible(true);
        });
        gridPanel.add(findBtn);
        
        // Button 3: Calculate Bill
        JButton billBtn = createButton("Calculate Bill", "Generate patient invoice", new Color(112, 173, 71));
        billBtn.addActionListener(e -> {
            SuccessDialog dialog = new SuccessDialog(
                DashboardUI.this,
                "Coming Soon",
                "Calculate Bill",
                "This feature is under development"
            );
            dialog.setVisible(true);
        });
        gridPanel.add(billBtn);
        
        // Button 4: View Reports
        JButton reportBtn = createButton("View Reports", "Appointment & revenue reports", new Color(237, 125, 49));
        reportBtn.addActionListener(e -> {
            SuccessDialog dialog = new SuccessDialog(
                DashboardUI.this,
                "Coming Soon",
                "View Reports",
                "This feature is under development"
            );
            dialog.setVisible(true);
        });
        gridPanel.add(reportBtn);
        
        // Button 5: Help
        JButton helpBtn = createButton("Help", "System instructions", new Color(68, 114, 196));
        helpBtn.addActionListener(e -> {
            SuccessDialog dialog = new SuccessDialog(
                DashboardUI.this,
                "Help",
                "System Instructions",
                "Step-by-step guide coming soon"
            );
            dialog.setVisible(true);
        });
        gridPanel.add(helpBtn);
        
        // Button 6: Exit System
        JButton exitBtn = createButton("Exit System", "Close application", new Color(192, 0, 0));
        exitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(DashboardUI.this,
                "Are you sure you want to exit?", "Exit Confirmation",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        gridPanel.add(exitBtn);
        
        welcomePanel.add(gridPanel, gbc);
        mainPanel.add(welcomePanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JButton createButton(String title, String desc, Color color) {
        JButton btn = new JButton();
        btn.setLayout(new BorderLayout());
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255,255,255,80), 1),
            BorderFactory.createEmptyBorder(18, 25, 18, 25)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(Color.WHITE);
        btn.add(titleLabel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel(desc, SwingConstants.CENTER);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        descLabel.setForeground(new Color(230, 240, 255));
        btn.add(descLabel, BorderLayout.SOUTH);
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(brighten(color));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    private Color brighten(Color c) {
        return new Color(
            Math.min(255, (int)(c.getRed() * 1.15)),
            Math.min(255, (int)(c.getGreen() * 1.15)),
            Math.min(255, (int)(c.getBlue() * 1.15))
        );
    }
}