package com.clinic;

import com.clinic.ui.LoginUI;
import javax.swing.SwingUtilities;

public class Main {
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    
                    javax.swing.UIManager.setLookAndFeel(
                        javax.swing.UIManager.getSystemLookAndFeelClassName()
                    );
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
         
                LoginUI loginUI = new LoginUI();
                loginUI.setVisible(true);
            }
        });
    }
}