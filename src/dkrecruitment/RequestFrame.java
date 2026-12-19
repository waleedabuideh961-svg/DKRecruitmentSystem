package dkrecruitment;

import javax.swing.JOptionPane;

public class RequestFrame extends javax.swing.JFrame {


    public RequestFrame() {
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
        jobInfo = new javax.swing.JLabel();
        lblJobTitle = new javax.swing.JLabel();
        jobTitle = new javax.swing.JTextField();
        lblEmployees = new javax.swing.JLabel();
        employees = new javax.swing.JTextField();
        requirements = new javax.swing.JLabel();
        lblQualification = new javax.swing.JLabel();
        qualification = new javax.swing.JComboBox<String>();
        lblExperience = new javax.swing.JLabel();
        experience = new javax.swing.JTextField();
        lblSkills = new javax.swing.JLabel();
        scrollSkills = new javax.swing.JScrollPane();
        skills = new javax.swing.JTextArea();
        workDetails = new javax.swing.JLabel();
        lblCountry = new javax.swing.JLabel();
        country = new javax.swing.JComboBox<String>();
        lblCity = new javax.swing.JLabel();
        city = new javax.swing.JTextField();
        lblDetails = new javax.swing.JLabel();
        scrollDetails = new javax.swing.JScrollPane();
        details = new javax.swing.JTextArea();
        submit = new javax.swing.JButton();
        cancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Submit Recruitment Request");
        setResizable(false);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dkrecruitment/logo.png")));
        brand.setText("DK Recruitment");
        brand.setFont(new java.awt.Font("Tahoma", 1, 18));
        brand.setForeground(new java.awt.Color(18, 53, 89));
        role.setText("Company");
        role.setFont(new java.awt.Font("Tahoma", 1, 13));
        logout.setText("Log Out");
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });
        heading.setText("Submit Recruitment Request");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Enter the job details required from DK Recruitment");
        jobInfo.setText("Job Information");
        jobInfo.setFont(new java.awt.Font("Tahoma", 1, 16));
        jobInfo.setForeground(new java.awt.Color(18, 53, 89));
        lblJobTitle.setText("Job Title");
        lblEmployees.setText("Number of Employees");
        requirements.setText("Requirements");
        requirements.setFont(new java.awt.Font("Tahoma", 1, 16));
        requirements.setForeground(new java.awt.Color(18, 53, 89));
        lblQualification.setText("Required Qualification");
        qualification.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Select qualification", "High School", "Diploma", "Bachelor", "Master", "PhD" }));
        lblExperience.setText("Required Experience (Years)");
        lblSkills.setText("Required Skills");
        skills.setLineWrap(true);
        skills.setWrapStyleWord(true);
        skills.setRows(3);
        skills.setColumns(20);
        scrollSkills.setViewportView(skills);
        workDetails.setText("Work Details");
        workDetails.setFont(new java.awt.Font("Tahoma", 1, 16));
        workDetails.setForeground(new java.awt.Color(18, 53, 89));
        lblCountry.setText("Work Country");
        country.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Select country", "Saudi Arabia", "Kuwait", "UAE", "Qatar", "Oman", "Jordan" }));
        lblCity.setText("Work City");
        lblDetails.setText("Other Job Details");
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setRows(3);
        details.setColumns(20);
        scrollDetails.setViewportView(details);
        submit.setText("Submit Request");
        submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitActionPerformed(evt);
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
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(jobInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblJobTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(jobTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblEmployees, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(employees, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(requirements, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblQualification, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(workDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblCountry, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(country, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 416, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblCity, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(submit, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 606, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(199).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 481, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 608, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 611, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 616, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 616, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 561, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 536, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(142).addComponent(jobInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 498, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(169).addComponent(lblJobTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 475, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(192).addComponent(jobTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 442, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(169).addComponent(lblEmployees, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 475, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(192).addComponent(employees, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 442, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(230).addComponent(requirements, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 410, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(257).addComponent(lblQualification, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 387, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(280).addComponent(qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 354, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(257).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 387, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(280).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 354, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(320).addComponent(lblSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 324, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(343).addComponent(scrollSkills, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 268, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(404).addComponent(workDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 236, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(430).addComponent(lblCountry, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 214, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(453).addComponent(country, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 181, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(430).addComponent(lblCity, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 214, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(453).addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 181, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(489).addComponent(lblDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 155, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(512).addComponent(scrollDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 83, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(601).addComponent(submit, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 30, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(603).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 32, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutActionPerformed

    private void submitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitActionPerformed
        if (jobTitle.getText().trim().isEmpty() || employees.getText().trim().isEmpty() || city.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete the job and location fields.");
            return;
        }
        try {
            if (Integer.parseInt(employees.getText()) <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a positive number of employees.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Recruitment request submitted.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid employee number.");
        }
    }//GEN-LAST:event_submitActionPerformed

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
                new RequestFrame().setVisible(true);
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
    private javax.swing.JLabel jobInfo;
    private javax.swing.JLabel lblJobTitle;
    private javax.swing.JTextField jobTitle;
    private javax.swing.JLabel lblEmployees;
    private javax.swing.JTextField employees;
    private javax.swing.JLabel requirements;
    private javax.swing.JLabel lblQualification;
    private javax.swing.JComboBox<String> qualification;
    private javax.swing.JLabel lblExperience;
    private javax.swing.JTextField experience;
    private javax.swing.JLabel lblSkills;
    private javax.swing.JScrollPane scrollSkills;
    private javax.swing.JTextArea skills;
    private javax.swing.JLabel workDetails;
    private javax.swing.JLabel lblCountry;
    private javax.swing.JComboBox<String> country;
    private javax.swing.JLabel lblCity;
    private javax.swing.JTextField city;
    private javax.swing.JLabel lblDetails;
    private javax.swing.JScrollPane scrollDetails;
    private javax.swing.JTextArea details;
    private javax.swing.JButton submit;
    private javax.swing.JButton cancel;
    // End of variables declaration//GEN-END:variables
}
