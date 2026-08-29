package com.clinic.ui;

import com.clinic.controller.LoginController;
import com.clinic.model.User;
import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    private JLabel statusLabel;
    
    private LoginController loginController;
    
    public LoginUI() {
        this.loginController = new LoginController();
        initUI();
    }
    
    private void initUI() {
        setTitle("Sunrise Dental Clinic");
        setSize(480, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        
        // Main panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(250, 250, 255),
                    0, getHeight(), new Color(235, 240, 250)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ===== Header =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 15, 0);
        
        JPanel brandPanel = new JPanel(new GridBagLayout());
        brandPanel.setOpaque(false);
        
        JPanel topLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(60, 100, 177));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        topLine.setOpaque(false);
        topLine.setPreferredSize(new Dimension(80, 10));
        
        GridBagConstraints brandGbc = new GridBagConstraints();
        brandGbc.gridx = 0;
        brandGbc.gridy = 0;
        brandGbc.insets = new Insets(0, 0, 5, 0);
        brandPanel.add(topLine, brandGbc);
        
        brandGbc.gridy = 1;
        brandGbc.insets = new Insets(0, 0, 0, 0);
        JLabel titleLabel = new JLabel("Sunrise Dental Clinic");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(new Color(30, 60, 114));
        brandPanel.add(titleLabel, brandGbc);
        
        brandGbc.gridy = 2;
        brandGbc.insets = new Insets(2, 0, 0, 0);
        JLabel subLabel = new JLabel("Patient Management System");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(100, 120, 160));
        brandPanel.add(subLabel, brandGbc);
        
        mainPanel.add(brandPanel, gbc);
        
        // ===== Username =====
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(15, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;
        
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userLabel.setForeground(new Color(60, 80, 120));
        mainPanel.add(userLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBackground(Color.WHITE);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        mainPanel.add(usernameField, gbc);
        
        // ===== Password =====
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLabel.setForeground(new Color(60, 80, 120));
        mainPanel.add(passLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBackground(Color.WHITE);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 220), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        mainPanel.add(passwordField, gbc);
        
        // ===== Status =====
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 6, 4, 6);
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(200, 60, 60));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(statusLabel, gbc);
        
        // ===== Buttons =====
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 0, 0, 0);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);
        
        loginButton = new JButton("Sign In");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(60, 100, 177));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(12, 45, 12, 45));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);
        
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(50, 85, 160));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(60, 100, 177));
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setForeground(new Color(120, 140, 170));
        cancelButton.setBackground(new Color(245, 245, 250));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(12, 45, 12, 45));
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setOpaque(true);
        cancelButton.setBorderPainted(false);
        
        cancelButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(235, 235, 245));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(245, 245, 250));
            }
        });
        
        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, gbc);
        
        // ===== Footer =====
        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 0, 0);
        JLabel footerLabel = new JLabel("st20318097_CIS6003_WRIT1");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(160, 175, 200));
        mainPanel.add(footerLabel, gbc);
        
        add(mainPanel);
        
        loginButton.addActionListener(e -> handleLogin());
        cancelButton.addActionListener(e -> System.exit(0));
        
        getRootPane().setDefaultButton(loginButton);
        usernameField.requestFocus();
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        statusLabel.setText(" ");
        
        if (username.isEmpty()) {
            statusLabel.setText("Please enter username");
            usernameField.requestFocus();
            return;
        }
        
        if (password.isEmpty()) {
            statusLabel.setText("Please enter password");
            passwordField.requestFocus();
            return;
        }
        
        loginButton.setEnabled(false);
        loginButton.setText("Verifying...");
        statusLabel.setForeground(new Color(60, 100, 177));
        statusLabel.setText("Checking credentials...");
        
        SwingWorker<User, Void> worker = new SwingWorker<User, Void>() {
            @Override
            protected User doInBackground() {
                return loginController.processLogin(username, password);
            }
            
            @Override
            protected void done() {
                try {
                    User loggedInUser = get();
                    
                    if (loggedInUser != null) {
                        statusLabel.setForeground(new Color(60, 180, 100));
                        statusLabel.setText("Welcome, " + loggedInUser.getFullName() + "!");
                        
                        // Use SuccessDialog instead of JOptionPane
                        SuccessDialog dialog = new SuccessDialog(
                            LoginUI.this,
                            "Login Successful",
                            "Welcome, " + loggedInUser.getFullName() + "!",
                            "Role: " + loggedInUser.getRole().toUpperCase()
                        );
                        dialog.setVisible(true);
                        
                        LoginUI.this.dispose();
                        new DashboardUI(loggedInUser);
                        
                    } else {
                        statusLabel.setForeground(new Color(200, 60, 60));
                        statusLabel.setText("Invalid username or password");
                        passwordField.setText("");
                        passwordField.requestFocus();
                    }
                    
                } catch (Exception ex) {
                    statusLabel.setForeground(new Color(200, 60, 60));
                    statusLabel.setText("Error: " + ex.getMessage());
                } finally {
                    loginButton.setEnabled(true);
                    loginButton.setText("Sign In");
                }
            }
        };
        worker.execute();
    }
}