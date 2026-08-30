package com.clinic.ui;

import javax.swing.*;
import java.awt.*;

public class HelpUI extends JFrame {

    public HelpUI() {
        initUI();
    }

    private void initUI() {
        setTitle("Sunrise Dental Clinic - Help");
        setSize(750, 620);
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
                        0, 0, new Color(240, 245, 250),
                        0, getHeight(), new Color(215, 225, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 45, 30, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 8, 0);

        JPanel topLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(60, 100, 160));
                g2d.setStroke(new BasicStroke(4));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        topLine.setOpaque(false);
        topLine.setPreferredSize(new Dimension(120, 12));
        mainPanel.add(topLine, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 4, 0);
        JLabel titleLabel = new JLabel("HELP & INSTRUCTIONS");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(50, 90, 140));
        mainPanel.add(titleLabel, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        JLabel subLabel = new JLabel("Step-by-step guide for using the Sunrise Dental Clinic System");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subLabel.setForeground(new Color(100, 130, 170));
        mainPanel.add(subLabel, gbc);

        
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 2),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        
        JEditorPane helpEditor = new JEditorPane();
        helpEditor.setEditable(false);
        helpEditor.setContentType("text/html");
        helpEditor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        helpEditor.setBackground(Color.WHITE);

        String htmlContent = 
                "<html><body style='font-family: Segoe UI; font-size: 14px; color: #2C3E50; padding: 10px;'>"
                + "<h2 style='color: #3A7BD5; text-align: center;'>SUNRISE DENTAL CLINIC</h2>"
                + "<h3 style='color: #3A7BD5; text-align: center;'>Patient Management System</h3>"
                + "<hr style='border: 1px solid #3A7BD5;'>"
                + "<h3 style='color: #2C3E50;'>1. LOGIN</h3>"
                + "<ul>"
                + "<li>Enter your username and password.</li>"
                + "<li>Default credentials: <b>admin / admin123</b></li>"
                + "<li>Click <b>'Sign In'</b> to access the dashboard.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>2. REGISTER APPOINTMENT</h3>"
                + "<ul>"
                + "<li>From the dashboard, click <b>'Register Appointment'</b>.</li>"
                + "<li>Fill in patient details (name, address, contact).</li>"
                + "<li>Select a dentist, treatment, and choose available date/time.</li>"
                + "<li>Click <b>'Register Appointment'</b> to save.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>3. FIND APPOINTMENT</h3>"
                + "<ul>"
                + "<li>Click <b>'Find Appointment'</b> on the dashboard.</li>"
                + "<li>Enter the appointment number (e.g., APT-0001).</li>"
                + "<li>View full patient and appointment details.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>4. CALCULATE BILL</h3>"
                + "<ul>"
                + "<li>Click <b>'Calculate Bill'</b> on the dashboard.</li>"
                + "<li>Enter the appointment number.</li>"
                + "<li>System generates invoice with consultation and treatment fees.</li>"
                + "<li>Click <b>'Print Receipt'</b> to view and confirm payment.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>5. VIEW REPORTS</h3>"
                + "<ul>"
                + "<li>Click <b>'View Reports'</b> on the dashboard.</li>"
                + "<li>View statistics for today and this week.</li>"
                + "<li>Review list of recent appointments.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>6. HELP</h3>"
                + "<ul>"
                + "<li>This section provides instructions for new staff.</li>"
                + "<li>Refer to it whenever you need guidance.</li>"
                + "</ul>"
                + "<h3 style='color: #2C3E50;'>7. EXIT SYSTEM</h3>"
                + "<ul>"
                + "<li>Click <b>'Exit System'</b> on the dashboard.</li>"
                + "<li>Confirm to close the application safely.</li>"
                + "</ul>"
                + "<hr style='border: 1px solid #D5D8DC;'>"
                + "<p style='text-align: center; color: #7F8C8D; font-style: italic;'>"
                + "For further assistance, contact the system administrator.</p>"
                + "</body></html>";

        helpEditor.setText(htmlContent);
        helpEditor.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(helpEditor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(contentPanel, gbc);

        
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 0, 0, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;

        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(60, 100, 160));
        closeButton.setFocusPainted(false);
        closeButton.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setOpaque(true);
        closeButton.setBorderPainted(false);

        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeButton.setBackground(new Color(80, 130, 180));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeButton.setBackground(new Color(60, 100, 160));
            }
        });

        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(closeButton);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }
}