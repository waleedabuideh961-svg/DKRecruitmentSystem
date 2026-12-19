package dkrecruitment;

import javax.swing.JOptionPane;

public class ProfileFrame extends javax.swing.JFrame {


    public ProfileFrame() {
        initComponents();
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        logo = new javax.swing.JLabel();
        brand = new javax.swing.JLabel();
        role = new javax.swing.JLabel();
        logout = new javax.swing.JButton();
        heading = new javax.swing.JLabel();
        subtitle = new javax.swing.JLabel();
        browse = new javax.swing.JButton();
        personal = new javax.swing.JLabel();
        lblBirth = new javax.swing.JLabel();
        birth = new javax.swing.JTextField();
        lblNationality = new javax.swing.JLabel();
        nationality = new javax.swing.JComboBox<String>();
        lblCity = new javax.swing.JLabel();
        city = new javax.swing.JTextField();
        lblEducation = new javax.swing.JLabel();
        education = new javax.swing.JComboBox<String>();
        professional = new javax.swing.JLabel();
        lblSpecialization = new javax.swing.JLabel();
        specialization = new javax.swing.JTextField();
        lblExperience = new javax.swing.JLabel();
        experience = new javax.swing.JTextField();
        lblSkills = new javax.swing.JLabel();
        scrollSkills = new javax.swing.JScrollPane();
        skills = new javax.swing.JTextArea();
        uploadLabel = new javax.swing.JLabel();
        choose = new javax.swing.JButton();
        fileName = new javax.swing.JLabel();
        save = new javax.swing.JButton();
        cancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("My Profile and CV");
        setResizable(false);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dkrecruitment/logo.png")));
        brand.setText("DK Recruitment");
        brand.setFont(new java.awt.Font("Tahoma", 1, 18));
        brand.setForeground(new java.awt.Color(18, 53, 89));
        role.setText("Candidate");
        role.setFont(new java.awt.Font("Tahoma", 1, 13));
        logout.setText("Log Out");
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });
        heading.setText("My Profile and CV");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Keep your personal and professional information up to date");
        browse.setText("Browse Jobs");
        browse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                browseActionPerformed(evt);
            }
        });
        personal.setText("Personal Information");
        personal.setFont(new java.awt.Font("Tahoma", 1, 16));
        personal.setForeground(new java.awt.Color(18, 53, 89));
        lblBirth.setText("Date of Birth (DD/MM/YYYY)");
        lblNationality.setText("Nationality");
        nationality.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Select nationality", "Jordanian", "Palestinian", "Egyptian", "Other" }));
        lblCity.setText("Current City");
        lblEducation.setText("Education Level");
        education.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Select qualification", "High School", "Diploma", "Bachelor", "Master", "PhD" }));
        professional.setText("Professional Information");
        professional.setFont(new java.awt.Font("Tahoma", 1, 16));
        professional.setForeground(new java.awt.Color(18, 53, 89));
        lblSpecialization.setText("Field of Specialization");
        lblExperience.setText("Years of Experience");
        lblSkills.setText("Skills");
        skills.setLineWrap(true);
        skills.setWrapStyleWord(true);
        skills.setRows(3);
        skills.setColumns(20);
        scrollSkills.setViewportView(skills);
        uploadLabel.setText("Upload CV");
        choose.setText("Choose File");
        choose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseActionPerformed(evt);
            }
        });
        fileName.setText("No file chosen (PDF or Word)");
        save.setText("Save Profile");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });
        cancel.setText("Cancel");
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 725, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(76).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 454, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(520).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 130, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(675).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 20, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(360).addComponent(browse, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(personal, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblBirth, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(birth, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblNationality, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(nationality, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblCity, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblEducation, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(education, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(professional, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(uploadLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 646, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(choose, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 631, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(174).addComponent(fileName, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 26, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 626, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(180).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 500, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 548, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 551, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 556, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 556, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 501, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 476, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(browse, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 555, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(143).addComponent(personal, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 437, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(173).addComponent(lblBirth, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 411, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(196).addComponent(birth, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 378, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(173).addComponent(lblNationality, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 411, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(196).addComponent(nationality, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 378, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(237).addComponent(lblCity, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 347, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(260).addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 314, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(237).addComponent(lblEducation, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 347, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(260).addComponent(education, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 314, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(302).addComponent(professional, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 278, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(333).addComponent(lblSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 251, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(356).addComponent(specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 218, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(333).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 251, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(356).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 218, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(397).addComponent(lblSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 187, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(420).addComponent(scrollSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 123, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(490).addComponent(uploadLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 95, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(512).addComponent(choose, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 61, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(512).addComponent(fileName, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 61, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(560).addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 13, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(561).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutActionPerformed

    private void browseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_browseActionPerformed
        new JobsFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_browseActionPerformed

    private void chooseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseActionPerformed
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        if (chooser.showOpenDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
            fileName.setText(chooser.getSelectedFile().getName());
        }
    }//GEN-LAST:event_chooseActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        if (city.getText().trim().isEmpty() || specialization.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your city and specialization.");
        } else {
            JOptionPane.showMessageDialog(this, "Profile saved in this prototype.");
            new JobsFrame().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_saveActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_cancelActionPerformed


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
                new ProfileFrame().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel logo;
    private javax.swing.JLabel brand;
    private javax.swing.JLabel role;
    private javax.swing.JButton logout;
    private javax.swing.JLabel heading;
    private javax.swing.JLabel subtitle;
    private javax.swing.JButton browse;
    private javax.swing.JLabel personal;
    private javax.swing.JLabel lblBirth;
    private javax.swing.JTextField birth;
    private javax.swing.JLabel lblNationality;
    private javax.swing.JComboBox<String> nationality;
    private javax.swing.JLabel lblCity;
    private javax.swing.JTextField city;
    private javax.swing.JLabel lblEducation;
    private javax.swing.JComboBox<String> education;
    private javax.swing.JLabel professional;
    private javax.swing.JLabel lblSpecialization;
    private javax.swing.JTextField specialization;
    private javax.swing.JLabel lblExperience;
    private javax.swing.JTextField experience;
    private javax.swing.JLabel lblSkills;
    private javax.swing.JScrollPane scrollSkills;
    private javax.swing.JTextArea skills;
    private javax.swing.JLabel uploadLabel;
    private javax.swing.JButton choose;
    private javax.swing.JLabel fileName;
    private javax.swing.JButton save;
    private javax.swing.JButton cancel;
    // End of variables declaration//GEN-END:variables
}
