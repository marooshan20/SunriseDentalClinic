package com.clinic.ui;

import com.clinic.controller.AppointmentController;
import com.clinic.model.Appointment;
import com.clinic.model.Patient;
import com.clinic.model.Dentist;
import com.clinic.model.Treatment;
import com.clinic.repository.DentistRepository;
import com.clinic.repository.TreatmentRepository;
import com.clinic.repository.AppointmentRepository;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AppointmentUI extends JFrame {
    
    private JTextField nameField, addressField, contactField;
    private JComboBox<String> dentistCombo, treatmentCombo;
    private JComboBox<String> dateCombo, timeCombo;
    private JButton registerButton, cancelButton;
    private JLabel statusLabel;
    
    private AppointmentController appointmentController;
    private DentistRepository dentistRepository;
    private TreatmentRepository treatmentRepository;
    private AppointmentRepository appointmentRepository;
    
    private List<Dentist> dentists;
    private List<Treatment> treatments;
    
    public AppointmentUI() {
        this.appointmentController = new AppointmentController();
        this.dentistRepository = new DentistRepository();
        this.treatmentRepository = new TreatmentRepository();
        this.appointmentRepository = new AppointmentRepository();
        initUI();
        loadData();
    }
    
    private void initUI() {
        setTitle("Sunrise Dental Clinic - Register Appointment");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        
        // Main panel with warm gradient (coral/peach)
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 240, 235),
                    0, getHeight(), new Color(255, 220, 210)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 45, 30, 45));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ===== Header =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 10, 0);
        
        JLabel titleLabel = new JLabel("Register New Appointment");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(160, 60, 50));
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        JLabel subLabel = new JLabel("Enter patient details and select available slot");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subLabel.setForeground(new Color(140, 100, 90));
        mainPanel.add(subLabel, gbc);
        
        // ===== PATIENT SECTION =====
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 6, 6, 6);
        JLabel sectionLabel = new JLabel("Patient Information");
        sectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sectionLabel.setForeground(new Color(160, 60, 50));
        mainPanel.add(sectionLabel, gbc);
        
        // Name
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        JLabel nameLabel = new JLabel("Full Name *");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nameLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(nameLabel, gbc);
        
        gbc.gridx = 1;
        nameField = new JTextField(15);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setBackground(Color.WHITE);
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(9, 14, 9, 14)
        ));
        mainPanel.add(nameField, gbc);
        
        // Address
        gbc.gridy = 4;
        gbc.gridx = 0;
        JLabel addressLabel = new JLabel("Address");
        addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        addressLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(addressLabel, gbc);
        
        gbc.gridx = 1;
        addressField = new JTextField(15);
        addressField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addressField.setBackground(Color.WHITE);
        addressField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(9, 14, 9, 14)
        ));
        mainPanel.add(addressField, gbc);
        
        // Contact
        gbc.gridy = 5;
        gbc.gridx = 0;
        JLabel contactLabel = new JLabel("Contact Number *");
        contactLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        contactLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(contactLabel, gbc);
        
        gbc.gridx = 1;
        contactField = new JTextField(15);
        contactField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contactField.setBackground(Color.WHITE);
        contactField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(9, 14, 9, 14)
        ));
        mainPanel.add(contactField, gbc);
        
        // ===== APPOINTMENT SECTION =====
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 6, 6, 6);
        JLabel apptSectionLabel = new JLabel("Appointment Details");
        apptSectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        apptSectionLabel.setForeground(new Color(160, 60, 50));
        mainPanel.add(apptSectionLabel, gbc);
        
        // Dentist
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.gridx = 0;
        JLabel dentistLabel = new JLabel("Select Dentist *");
        dentistLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        dentistLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(dentistLabel, gbc);
        
        gbc.gridx = 1;
        dentistCombo = new JComboBox<>();
        dentistCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dentistCombo.setBackground(Color.WHITE);
        dentistCombo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        dentistCombo.addActionListener(e -> loadAvailableDates());
        mainPanel.add(dentistCombo, gbc);
        
        // Treatment
        gbc.gridy = 8;
        gbc.gridx = 0;
        JLabel treatmentLabel = new JLabel("Select Treatment *");
        treatmentLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        treatmentLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(treatmentLabel, gbc);
        
        gbc.gridx = 1;
        treatmentCombo = new JComboBox<>();
        treatmentCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        treatmentCombo.setBackground(Color.WHITE);
        treatmentCombo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        mainPanel.add(treatmentCombo, gbc);
        
        // Available Date
        gbc.gridy = 9;
        gbc.gridx = 0;
        JLabel dateLabel = new JLabel("Available Date *");
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        dateLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(dateLabel, gbc);
        
        gbc.gridx = 1;
        dateCombo = new JComboBox<>();
        dateCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateCombo.setBackground(Color.WHITE);
        dateCombo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        dateCombo.addActionListener(e -> loadAvailableTimes());
        mainPanel.add(dateCombo, gbc);
        
        // Available Time
        gbc.gridy = 10;
        gbc.gridx = 0;
        JLabel timeLabel = new JLabel("Available Time *");
        timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        timeLabel.setForeground(new Color(120, 80, 70));
        mainPanel.add(timeLabel, gbc);
        
        gbc.gridx = 1;
        timeCombo = new JComboBox<>();
        timeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        timeCombo.setBackground(Color.WHITE);
        timeCombo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 180, 170), 1),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        mainPanel.add(timeCombo, gbc);
        
        // ===== Status =====
        gbc.gridy = 11;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 6, 4, 6);
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(200, 80, 60));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(statusLabel, gbc);
        
        // ===== Buttons =====
        gbc.gridy = 12;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 0, 0, 0);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);
        
        registerButton = new JButton("Register Appointment");
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBackground(new Color(180, 90, 70));
        registerButton.setFocusPainted(false);
        registerButton.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setOpaque(true);
        registerButton.setBorderPainted(false);
        
        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(200, 100, 80));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(180, 90, 70));
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setForeground(new Color(140, 110, 100));
        cancelButton.setBackground(new Color(245, 235, 230));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setOpaque(true);
        cancelButton.setBorderPainted(false);
        
        cancelButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(235, 220, 215));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(245, 235, 230));
            }
        });
        
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, gbc);
        
        add(mainPanel);
        
        registerButton.addActionListener(e -> handleRegister());
        cancelButton.addActionListener(e -> dispose());
    }
    
    private void loadData() {
        // Load dentists from database
        dentists = dentistRepository.findAll();
        dentistCombo.removeAllItems();
        for (Dentist d : dentists) {
            dentistCombo.addItem(d.getName() + " (" + d.getSpecialization() + ")");
        }
        
        // Load treatments from database
        treatments = treatmentRepository.findAll();
        treatmentCombo.removeAllItems();
        for (Treatment t : treatments) {
            treatmentCombo.addItem(t.getTreatmentType() + " - LKR " + t.getTreatmentFee());
        }
        
        // Load initial available dates
        loadAvailableDates();
    }
    
    private void loadAvailableDates() {
        dateCombo.removeAllItems();
        timeCombo.removeAllItems();
        
        if (dentistCombo.getSelectedIndex() < 0) return;
        
        // Generate next 7 days with day names
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd (EEE)");
        for (int i = 0; i < 7; i++) {
            LocalDate date = LocalDate.now().plusDays(i);
            dateCombo.addItem(date.format(dateFormatter));
        }
    }
    
    private void loadAvailableTimes() {
        timeCombo.removeAllItems();
        
        if (dentistCombo.getSelectedIndex() < 0 || dateCombo.getSelectedIndex() < 0) return;
        
        int dentistId = dentists.get(dentistCombo.getSelectedIndex()).getDentistId();
        LocalDate selectedDate = LocalDate.now().plusDays(dateCombo.getSelectedIndex());
        
        // Available time slots (morning and afternoon)
        String[] timeSlots = {"09:00", "09:30", "10:00", "10:30", "11:00", "11:30", 
                              "14:00", "14:30", "15:00", "15:30", "16:00", "16:30"};
        
        for (String time : timeSlots) {
            LocalTime slotTime = LocalTime.parse(time);
            boolean isAvailable = !appointmentRepository.existsConflict(
                dentistId, selectedDate, slotTime
            );
            if (isAvailable) {
                timeCombo.addItem(time);
            }
        }
        
        if (timeCombo.getItemCount() == 0) {
            timeCombo.addItem("No slots available");
        }
    }
    
    private void handleRegister() {
        // Validation
        if (nameField.getText().trim().isEmpty()) {
            statusLabel.setText("Patient name is required");
            return;
        }
        if (contactField.getText().trim().isEmpty()) {
            statusLabel.setText("Contact number is required");
            return;
        }
        if (dentistCombo.getSelectedIndex() < 0) {
            statusLabel.setText("Please select a dentist");
            return;
        }
        if (treatmentCombo.getSelectedIndex() < 0) {
            statusLabel.setText("Please select a treatment");
            return;
        }
        if (dateCombo.getSelectedIndex() < 0) {
            statusLabel.setText("Please select a date");
            return;
        }
        if (timeCombo.getSelectedIndex() < 0 || "No slots available".equals(timeCombo.getSelectedItem())) {
            statusLabel.setText("Please select an available time");
            return;
        }
        
        // Build Patient
        Patient patient = new Patient();
        patient.setName(nameField.getText().trim());
        patient.setAddress(addressField.getText().trim());
        patient.setContactNumber(contactField.getText().trim());
        
        // Build Appointment
        Appointment appointment = new Appointment();
        appointment.setDentistId(dentists.get(dentistCombo.getSelectedIndex()).getDentistId());
        appointment.setTreatmentId(treatments.get(treatmentCombo.getSelectedIndex()).getTreatmentId());
        appointment.setAppointmentDate(LocalDate.now().plusDays(dateCombo.getSelectedIndex()));
        appointment.setAppointmentTime(LocalTime.parse((String) timeCombo.getSelectedItem()));
        appointment.setStatus("scheduled");
        
        // Register
        boolean success = appointmentController.registerAppointment(appointment, patient);
        if (success) {
            statusLabel.setForeground(new Color(60, 160, 100));
            statusLabel.setText("Appointment registered successfully!");
            
            // Use SuccessDialog (beautiful popup)
            SuccessDialog dialog = new SuccessDialog(
                this,
                "Appointment Confirmed",
                "Appointment #" + appointment.getAppointmentNumber() + " created",
                "Date: " + appointment.getAppointmentDate() + " | Time: " + appointment.getAppointmentTime()
            );
            dialog.setVisible(true);
            dispose();
        } else {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("Failed to register appointment");
        }
    }
}