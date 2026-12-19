package dkrecruitment;

import javax.swing.JOptionPane;

public class RegisterFrame extends javax.swing.JFrame {


    public RegisterFrame() {
        initComponents();
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        logo = new javax.swing.JLabel();
        brand = new javax.swing.JLabel();
        heading = new javax.swing.JLabel();
        subtitle = new javax.swing.JLabel();
        lblFullName = new javax.swing.JLabel();
        fullName = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        lblMobile = new javax.swing.JLabel();
        mobile = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        password = new javax.swing.JPasswordField();
        lblConfirmPassword = new javax.swing.JLabel();
        confirmPassword = new javax.swing.JPasswordField();
        create = new javax.swing.JButton();
        back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Create Candidate Account");
        setResizable(false);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dkrecruitment/logo.png")));
        brand.setText("DK Recruitment");
        brand.setFont(new java.awt.Font("Tahoma", 1, 18));
        brand.setForeground(new java.awt.Color(18, 53, 89));
        heading.setText("Create Candidate Account");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Register to submit your CV and apply for jobs");
        lblFullName.setText("Full Name");
        lblEmail.setText("Email Address");
        lblMobile.setText("Mobile Number");
        lblPassword.setText("Password");
        lblConfirmPassword.setText("Confirm Password");
        create.setText("Create Account");
        create.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createActionPerformed(evt);
            }
        });
        back.setText("Back to Log In");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 555, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(76).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 284, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(lblFullName, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(fullName, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(lblMobile, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(mobile, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(lblConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(confirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(100).addComponent(create, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 100, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(210).addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 210, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 478, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 481, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 431, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 406, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(146).addComponent(lblFullName, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 368, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(169).addComponent(fullName, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 335, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(206).addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 308, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(229).addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 275, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(266).addComponent(lblMobile, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 248, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(289).addComponent(mobile, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 215, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(326).addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 188, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(349).addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 155, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(386).addComponent(lblConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 128, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(409).addComponent(confirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 95, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(453).addComponent(create, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 48, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(496).addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 9, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void createActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createActionPerformed
        String pass = new String(password.getPassword());
        if (fullName.getText().trim().isEmpty() || !email.getText().contains("@") ||
            mobile.getText().trim().isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all fields.");
        } else if (!pass.equals(new String(confirmPassword.getPassword()))) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.");
        } else {
            LoginFrame.registeredEmail = email.getText().trim();
            LoginFrame.registeredPassword = pass;
            JOptionPane.showMessageDialog(this, "Account created successfully.");
            new LoginFrame().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_createActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_backActionPerformed


    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Use the default Swing look and feel.
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegisterFrame().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel logo;
    private javax.swing.JLabel brand;
    private javax.swing.JLabel heading;
    private javax.swing.JLabel subtitle;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JTextField fullName;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JTextField email;
    private javax.swing.JLabel lblMobile;
    private javax.swing.JTextField mobile;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JPasswordField password;
    private javax.swing.JLabel lblConfirmPassword;
    private javax.swing.JPasswordField confirmPassword;
    private javax.swing.JButton create;
    private javax.swing.JButton back;
    // End of variables declaration//GEN-END:variables
}
