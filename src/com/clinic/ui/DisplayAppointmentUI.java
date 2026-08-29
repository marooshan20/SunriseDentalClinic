package com.clinic.ui;

import com.clinic.model.Appointment;
import com.clinic.model.Patient;
import com.clinic.model.Dentist;
import com.clinic.model.Treatment;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.DentistRepository;
import com.clinic.repository.TreatmentRepository;
import javax.swing.*;
import java.awt.*;

public class DisplayAppointmentUI extends JFrame {
    
    private JTextField searchField;
    private JButton searchButton, cancelButton;
    private JLabel statusLabel;
    private JPanel detailsPanel;
    
    private AppointmentRepository appointmentRepository;
    private PatientRepository patientRepository;
    private DentistRepository dentistRepository;
    private TreatmentRepository treatmentRepository;
    
    public DisplayAppointmentUI() {
        this.appointmentRepository = new AppointmentRepository();
        this.patientRepository = new PatientRepository();
        this.dentistRepository = new DentistRepository();
        this.treatmentRepository = new TreatmentRepository();
        initUI();
    }
    
    private void initUI() {
        setTitle("Sunrise Dental Clinic - Find Appointment");
        setSize(650, 580);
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
                    0, 0, new Color(245, 250, 245),
                    0, getHeight(), new Color(225, 240, 225)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 45, 30, 45));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 5, 0);
        
        JPanel topLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(80, 150, 110));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        topLine.setOpaque(false);
        topLine.setPreferredSize(new Dimension(120, 10));
        mainPanel.add(topLine, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 2, 0);
        JLabel titleLabel = new JLabel("Find Appointment");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(60, 130, 90));
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 15, 0);
        JLabel subLabel = new JLabel("Enter appointment number to view full details");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(120, 170, 140));
        mainPanel.add(subLabel, gbc);
        
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        
        JLabel searchLabel = new JLabel("Appointment Number");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchLabel.setForeground(new Color(70, 140, 100));
        mainPanel.add(searchLabel, gbc);
        
        gbc.gridx = 1;
        searchField = new JTextField(15);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 210, 185), 1),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));
        searchField.setToolTipText("Enter appointment number (e.g., APT-0001)");
        mainPanel.add(searchField, gbc);
       
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 8, 10, 8);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 5));
        buttonPanel.setOpaque(false);
        
        searchButton = new JButton("Search Appointment");
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchButton.setForeground(Color.WHITE);
        searchButton.setBackground(new Color(80, 150, 110));
        searchButton.setFocusPainted(false);
        searchButton.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchButton.setOpaque(true);
        searchButton.setBorderPainted(false);
        
        searchButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                searchButton.setBackground(new Color(90, 170, 120));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                searchButton.setBackground(new Color(80, 150, 110));
            }
        });
        
        cancelButton = new JButton("Close");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setForeground(new Color(120, 170, 140));
        cancelButton.setBackground(new Color(245, 250, 245));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setOpaque(true);
        cancelButton.setBorderPainted(false);
        
        cancelButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(235, 245, 235));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(245, 250, 245));
            }
        });
        
        buttonPanel.add(searchButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, gbc);
       
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 8, 10, 8);
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusLabel.setForeground(new Color(200, 80, 60));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(statusLabel, gbc);
        
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 8, 6, 8);
        
        detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridBagLayout());
        detailsPanel.setBackground(new Color(255, 255, 255, 240));
        detailsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 210, 185), 1),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));
        detailsPanel.setVisible(false);
        mainPanel.add(detailsPanel, gbc);
        
        add(mainPanel);
        
        searchButton.addActionListener(e -> handleSearch());
        cancelButton.addActionListener(e -> dispose());
        
        getRootPane().setDefaultButton(searchButton);
        searchField.requestFocus();
    }
    
    private void handleSearch() {
        String appointmentNumber = searchField.getText().trim().toUpperCase();
        detailsPanel.setVisible(false);
        detailsPanel.removeAll();
        
        if (appointmentNumber.isEmpty()) {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("Please enter an appointment number");
            return;
        }
        
        statusLabel.setText("Searching...");
        statusLabel.setForeground(new Color(80, 150, 110));
        
        try {
            Appointment appointment = appointmentRepository.findByNumber(appointmentNumber);
            
            if (appointment == null) {
                statusLabel.setForeground(new Color(200, 80, 60));
                statusLabel.setText("Appointment #" + appointmentNumber + " not found. Try APT-0001");
                return;
            }
            
            Patient patient = patientRepository.findById(appointment.getPatientId());
            Dentist dentist = dentistRepository.findById(appointment.getDentistId());
            Treatment treatment = treatmentRepository.findById(appointment.getTreatmentId());
            
            if (patient == null || dentist == null || treatment == null) {
                statusLabel.setForeground(new Color(200, 80, 60));
                statusLabel.setText("Error retrieving appointment details");
                return;
            }
            
            detailsPanel.removeAll();
            detailsPanel.setLayout(new GridBagLayout());
            
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(6, 10, 6, 10);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.insets = new Insets(0, 10, 8, 10);
            
            JLabel headerLabel = new JLabel("APPOINTMENT DETAILS");
            headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerLabel.setForeground(new Color(60, 130, 90));
            detailsPanel.add(headerLabel, gbc);
            
            gbc.gridy = 1;
            gbc.insets = new Insets(0, 10, 12, 10);
            JPanel linePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setColor(new Color(180, 210, 185));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawLine(0, 5, getWidth(), 5);
                }
            };
            linePanel.setOpaque(false);
            linePanel.setPreferredSize(new Dimension(350, 10));
            detailsPanel.add(linePanel, gbc);
            
            gbc.gridwidth = 1;
            gbc.insets = new Insets(5, 10, 5, 10);
            gbc.anchor = GridBagConstraints.WEST;
            
            Color labelColor = new Color(70, 140, 100);
            Color valueColor = new Color(50, 70, 60);
            Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
            Font valueFont = new Font("Segoe UI", Font.PLAIN, 14);
            
            int row = 2;
            addDetailRow(gbc, row++, "Appointment Number", appointment.getAppointmentNumber(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Patient Name", patient.getName(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Contact Number", patient.getContactNumber(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Address", patient.getAddress() != null ? patient.getAddress() : "N/A", labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Dentist", dentist.getName(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Specialization", dentist.getSpecialization(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Treatment", treatment.getTreatmentType(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Date", appointment.getAppointmentDate().toString(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Time", appointment.getAppointmentTime().toString(), labelColor, valueColor, labelFont, valueFont);
            addDetailRow(gbc, row++, "Status", appointment.getStatus().toUpperCase(), labelColor, new Color(60, 160, 100), labelFont, valueFont);
            
            gbc.gridx = 0;
            gbc.gridy = row;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(12, 10, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            JLabel footerLabel = new JLabel("View details above | Contact reception for changes");
            footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
            footerLabel.setForeground(new Color(160, 190, 170));
            detailsPanel.add(footerLabel, gbc);
            
            detailsPanel.setVisible(true);
            detailsPanel.revalidate();
            detailsPanel.repaint();
            
            statusLabel.setForeground(new Color(60, 160, 100));
            statusLabel.setText("Appointment found! Details displayed below.");
        } catch (Exception e) {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void addDetailRow(GridBagConstraints gbc, int row, String label, String value, 
                              Color labelColor, Color valueColor, Font labelFont, Font valueFont) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        JLabel labelComp = new JLabel(label + ":");
        labelComp.setFont(labelFont);
        labelComp.setForeground(labelColor);
        detailsPanel.add(labelComp, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(valueFont);
        valueComp.setForeground(valueColor);
        detailsPanel.add(valueComp, gbc);
    }
}