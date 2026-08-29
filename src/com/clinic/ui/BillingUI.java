package com.clinic.ui;

import com.clinic.model.Bill;
import com.clinic.service.BillingService;
import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class BillingUI extends JFrame {
    
    private JTextField searchField;
    private JButton searchButton, printButton, cancelButton;
    private JLabel statusLabel;
    private JPanel billPanel;
    
    private BillingService billingService;
    private Bill currentBill;
    
    public BillingUI() {
        this.billingService = new BillingService();
        initUI();
    }
    
    private void initUI() {
        setTitle("Sunrise Dental Clinic - Billing");
        setSize(680, 660);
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
                    0, 0, new Color(248, 245, 252),
                    0, getHeight(), new Color(235, 228, 245)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 50, 35, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 6, 0);
        
        JPanel topLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(140, 110, 180));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        topLine.setOpaque(false);
        topLine.setPreferredSize(new Dimension(100, 10));
        mainPanel.add(topLine, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 2, 0);
        JLabel titleLabel = new JLabel("Calculate and Print Bill");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(new Color(100, 70, 150));
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 18, 0);
        JLabel subLabel = new JLabel("Enter appointment number to generate invoice");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subLabel.setForeground(new Color(160, 130, 190));
        mainPanel.add(subLabel, gbc);
        
        
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        
        JLabel searchLabel = new JLabel("Appointment Number");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchLabel.setForeground(new Color(130, 90, 170));
        mainPanel.add(searchLabel, gbc);
        
        gbc.gridx = 1;
        searchField = new JTextField(15);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 180, 225), 1),
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        ));
        searchField.setToolTipText("Example: APT-0001");
        mainPanel.add(searchField, gbc);
        
        
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);
        
        searchButton = new JButton("Generate Bill");
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        searchButton.setForeground(Color.WHITE);
        searchButton.setBackground(new Color(130, 90, 180));
        searchButton.setFocusPainted(false);
        searchButton.setBorder(BorderFactory.createEmptyBorder(14, 40, 14, 40));
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchButton.setOpaque(true);
        searchButton.setBorderPainted(false);
        
        searchButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                searchButton.setBackground(new Color(150, 110, 200));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                searchButton.setBackground(new Color(130, 90, 180));
            }
        });
        
        printButton = new JButton("Print Receipt");
        printButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        printButton.setForeground(Color.WHITE);
        printButton.setBackground(new Color(60, 160, 100));
        printButton.setFocusPainted(false);
        printButton.setBorder(BorderFactory.createEmptyBorder(14, 40, 14, 40));
        printButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        printButton.setOpaque(true);
        printButton.setBorderPainted(false);
        printButton.setEnabled(false);
        
        printButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (printButton.isEnabled()) {
                    printButton.setBackground(new Color(70, 180, 110));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (printButton.isEnabled()) {
                    printButton.setBackground(new Color(60, 160, 100));
                }
            }
        });
         
        cancelButton = new JButton("Close");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cancelButton.setForeground(new Color(150, 120, 180));
        cancelButton.setBackground(new Color(245, 242, 250));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(14, 40, 14, 40));
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setOpaque(true);
        cancelButton.setBorderPainted(false);
        
        cancelButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(235, 230, 245));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelButton.setBackground(new Color(245, 242, 250));
            }
        });
        
        buttonPanel.add(searchButton);
        buttonPanel.add(printButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, gbc);
        
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(6, 10, 12, 10);
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(200, 80, 60));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(statusLabel, gbc);
        
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        billPanel = new JPanel();
        billPanel.setLayout(new GridBagLayout());
        billPanel.setBackground(Color.WHITE);
        billPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 180, 225), 1),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        billPanel.setVisible(false);
        mainPanel.add(billPanel, gbc);
        
        add(mainPanel);
        
        searchButton.addActionListener(e -> handleSearch());
        printButton.addActionListener(e -> handlePrint());
        cancelButton.addActionListener(e -> dispose());
        
        getRootPane().setDefaultButton(searchButton);
        searchField.requestFocus();
    }
    
    private void handleSearch() {
        String appointmentNumber = searchField.getText().trim().toUpperCase();
        billPanel.setVisible(false);
        billPanel.removeAll();
        printButton.setEnabled(false);
        
        if (appointmentNumber.isEmpty()) {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("Please enter an appointment number");
            return;
        }
        
        statusLabel.setText("Generating bill...");
        statusLabel.setForeground(new Color(130, 90, 170));
        
        try {
            currentBill = billingService.generateBill(appointmentNumber);
            
            if (currentBill == null) {
                statusLabel.setForeground(new Color(200, 80, 60));
                statusLabel.setText("Appointment not found or already billed. Try APT-0001");
                return;
            }
            
            displayBill(currentBill);
            
            statusLabel.setForeground(new Color(60, 160, 100));
            statusLabel.setText("Bill generated successfully!");
            printButton.setEnabled(true);
        } catch (Exception e) {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void displayBill(Bill bill) {
        billPanel.removeAll();
        billPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "LK"));
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 10, 5, 10);
        
        JLabel nameLabel = new JLabel("SUNRISE DENTAL CLINIC");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        nameLabel.setForeground(new Color(100, 70, 150));
        billPanel.add(nameLabel, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 10, 10, 10);
        JLabel receiptLabel = new JLabel("Patient Invoice");
        receiptLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        receiptLabel.setForeground(new Color(160, 130, 190));
        billPanel.add(receiptLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 10, 12, 10);
        JPanel linePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(200, 180, 225));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        linePanel.setOpaque(false);
        linePanel.setPreferredSize(new Dimension(350, 10));
        billPanel.add(linePanel, gbc);
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        Color labelColor = new Color(130, 90, 170);
        Color valueColor = new Color(50, 50, 60);
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font valueFont = new Font("Segoe UI", Font.PLAIN, 15);
        
        int row = 3;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        JLabel idLabel = new JLabel("Bill ID:");
        idLabel.setFont(labelFont);
        idLabel.setForeground(labelColor);
        billPanel.add(idLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel idValue = new JLabel("#" + bill.getBillId());
        idValue.setFont(valueFont);
        idValue.setForeground(valueColor);
        billPanel.add(idValue, gbc);
        row++;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(labelFont);
        dateLabel.setForeground(labelColor);
        billPanel.add(dateLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel dateValue = new JLabel(bill.getBillDate().toString());
        dateValue.setFont(valueFont);
        dateValue.setForeground(valueColor);
        billPanel.add(dateValue, gbc);
        row++;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel statusLabel2 = new JLabel("Status:");
        statusLabel2.setFont(labelFont);
        statusLabel2.setForeground(labelColor);
        billPanel.add(statusLabel2, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel statusValue = new JLabel(bill.getStatus().toUpperCase());
        statusValue.setFont(valueFont);
        statusValue.setForeground(bill.getStatus().equals("paid") ? new Color(60, 160, 100) : new Color(200, 150, 50));
        billPanel.add(statusValue, gbc);
        row++;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        JPanel linePanel2 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(220, 210, 230));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawLine(0, 5, getWidth(), 5);
            }
        };
        linePanel2.setOpaque(false);
        linePanel2.setPreferredSize(new Dimension(350, 10));
        billPanel.add(linePanel2, gbc);
        row++;
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        JLabel consultLabel = new JLabel("Consultation Fee:");
        consultLabel.setFont(labelFont);
        consultLabel.setForeground(labelColor);
        billPanel.add(consultLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel consultValue = new JLabel(currencyFormat.format(bill.getConsultationFee()));
        consultValue.setFont(valueFont);
        consultValue.setForeground(valueColor);
        billPanel.add(consultValue, gbc);
        row++;
        
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel treatLabel = new JLabel("Treatment Fee:");
        treatLabel.setFont(labelFont);
        treatLabel.setForeground(labelColor);
        billPanel.add(treatLabel, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel treatValue = new JLabel(currencyFormat.format(bill.getTreatmentFee()));
        treatValue.setFont(valueFont);
        treatValue.setForeground(valueColor);
        billPanel.add(treatValue, gbc);
        row++;
       
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        totalPanel.setOpaque(false);
        
        JLabel totalLabel = new JLabel("TOTAL AMOUNT:");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(new Color(100, 70, 150));
        totalPanel.add(totalLabel);
        
        JLabel totalValue = new JLabel(currencyFormat.format(bill.getTotalAmount()));
        totalValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
        totalValue.setForeground(new Color(60, 160, 100));
        totalPanel.add(totalValue);
        
        billPanel.add(totalPanel, gbc);
        row++;
        
        gbc.gridy = row;
        gbc.insets = new Insets(15, 10, 0, 10);
        JLabel footerLabel = new JLabel("Thank you for choosing Sunrise Dental Clinic");
        footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        footerLabel.setForeground(new Color(180, 150, 210));
        billPanel.add(footerLabel, gbc);
        
        billPanel.setVisible(true);
        billPanel.revalidate();
        billPanel.repaint();
    }
    
    private void handlePrint() {
        if (currentBill == null) {
            statusLabel.setForeground(new Color(200, 80, 60));
            statusLabel.setText("No bill to print. Generate bill first.");
            return;
        }
        
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "LK"));
        
        String receipt = "================================\n";
        receipt += "    SUNRISE DENTAL CLINIC\n";
        receipt += "    Patient Receipt\n";
        receipt += "================================\n\n";
        receipt += "Bill ID: #" + currentBill.getBillId() + "\n";
        receipt += "Date: " + currentBill.getBillDate() + "\n";
        receipt += "Status: " + currentBill.getStatus().toUpperCase() + "\n";
        receipt += "--------------------------------\n";
        receipt += "Consultation Fee: " + currencyFormat.format(currentBill.getConsultationFee()) + "\n";
        receipt += "Treatment Fee:   " + currencyFormat.format(currentBill.getTreatmentFee()) + "\n";
        receipt += "--------------------------------\n";
        receipt += "TOTAL:           " + currencyFormat.format(currentBill.getTotalAmount()) + "\n";
        receipt += "================================\n";
        receipt += "Thank you for choosing us !!\n";
        receipt += "Sunrise Dental Clinic!!\n";
        receipt += "================================\n";
        
        JTextArea receiptArea = new JTextArea(receipt);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        receiptArea.setEditable(false);
        receiptArea.setBackground(new Color(255, 255, 255));
        receiptArea.setForeground(Color.BLACK);
        
        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.setPreferredSize(new Dimension(450, 400));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 180, 225), 2));
        
        int option = JOptionPane.showConfirmDialog(
            this, 
            scrollPane, 
            "Receipt - Sunrise Dental Clinic", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (option == JOptionPane.OK_OPTION) {
            // Mark as paid
            currentBill.setStatus("paid");
            statusLabel.setForeground(new Color(60, 160, 100));
            statusLabel.setText("Bill marked as PAID. Thank you!");
            printButton.setEnabled(false);
            // Update bill display to show paid status
            displayBill(currentBill);
        }
    }
}