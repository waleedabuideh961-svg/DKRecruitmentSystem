package dkrecruitment;

import javax.swing.JOptionPane;

public class JobsFrame extends javax.swing.JFrame {


    public JobsFrame() {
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
        profile = new javax.swing.JButton();
        lblKeyword = new javax.swing.JLabel();
        keyword = new javax.swing.JTextField();
        lblCountry = new javax.swing.JLabel();
        country = new javax.swing.JComboBox<String>();
        lblCategory = new javax.swing.JLabel();
        category = new javax.swing.JComboBox<String>();
        search = new javax.swing.JButton();
        available = new javax.swing.JLabel();
        result = new javax.swing.JLabel();
        job1 = new javax.swing.JLabel();
        description1 = new javax.swing.JLabel();
        apply1 = new javax.swing.JButton();
        details1 = new javax.swing.JButton();
        job2 = new javax.swing.JLabel();
        description2 = new javax.swing.JLabel();
        apply2 = new javax.swing.JButton();
        details2 = new javax.swing.JButton();
        job3 = new javax.swing.JLabel();
        description3 = new javax.swing.JLabel();
        apply3 = new javax.swing.JButton();
        details3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Browse Job Opportunities");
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
        heading.setText("Browse Job Opportunities");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Search the available vacancies and apply");
        profile.setText("My Profile");
        profile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profileActionPerformed(evt);
            }
        });
        lblKeyword.setText("Keyword");
        lblCountry.setText("Country");
        country.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "All countries", "Saudi Arabia", "Kuwait", "UAE", "Qatar", "Oman", "Jordan" }));
        lblCategory.setText("Job Category");
        category.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "All categories", "Education", "Finance", "Healthcare" }));
        search.setText("Search");
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        available.setText("Available Vacancies");
        available.setFont(new java.awt.Font("Tahoma", 1, 16));
        available.setForeground(new java.awt.Color(18, 53, 89));
        result.setText("3 matching results");
        job1.setText("English Teacher");
        job1.setFont(new java.awt.Font("Tahoma", 1, 16));
        job1.setForeground(new java.awt.Color(18, 53, 89));
        description1.setText("Sample School - Saudi Arabia, Riyadh");
        apply1.setText("Apply Now");
        apply1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apply1ActionPerformed(evt);
            }
        });
        details1.setText("View Details");
        details1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                details1ActionPerformed(evt);
            }
        });
        job2.setText("Accountant");
        job2.setFont(new java.awt.Font("Tahoma", 1, 16));
        job2.setForeground(new java.awt.Color(18, 53, 89));
        description2.setText("Sample Company - Kuwait, Kuwait City");
        apply2.setText("Apply Now");
        apply2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apply2ActionPerformed(evt);
            }
        });
        details2.setText("View Details");
        details2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                details2ActionPerformed(evt);
            }
        });
        job3.setText("Nurse");
        job3.setFont(new java.awt.Font("Tahoma", 1, 16));
        job3.setForeground(new java.awt.Color(18, 53, 89));
        description3.setText("Sample Hospital - UAE, Dubai");
        apply3.setText("Apply Now");
        apply3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apply3ActionPerformed(evt);
            }
        });
        details3.setText("View Details");
        details3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                details3ActionPerformed(evt);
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
                .addGroup(layout.createSequentialGroup().addGap(360).addComponent(profile, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 531, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(keyword, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 531, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(270).addComponent(lblCountry, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 360, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(270).addComponent(country, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 360, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(441).addComponent(lblCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 168, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(441).addComponent(category, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 168, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(633).addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(available, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 286, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(590).addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(job1, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(description1, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(498).addComponent(apply1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 167, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(634).addComponent(details1, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(job2, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(description2, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(498).addComponent(apply2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 167, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(634).addComponent(details2, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(job3, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(35).addComponent(description3, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 305, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(498).addComponent(apply3, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 167, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(634).addComponent(details3, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 468, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 471, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 476, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 476, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 421, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 396, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(profile, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 475, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 359, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(keyword, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 326, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblCountry, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 359, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(country, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 326, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 359, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(category, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 326, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 326, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(215).addComponent(available, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(215).addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(251).addComponent(job1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 246, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(280).addComponent(description1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 221, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(261).addComponent(apply1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 232, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(261).addComponent(details1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 232, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(334).addComponent(job2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 163, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(363).addComponent(description2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 138, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(344).addComponent(apply2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 149, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(344).addComponent(details2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 149, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(417).addComponent(job3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 80, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(446).addComponent(description3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 55, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(427).addComponent(apply3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 66, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(427).addComponent(details3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 66, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutActionPerformed

    private void profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profileActionPerformed
        new ProfileFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_profileActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        String word = keyword.getText().toLowerCase().trim();
        String selectedCountry = country.getSelectedItem().toString();
        String selectedCategory = category.getSelectedItem().toString();
        boolean first = ("english teacher school riyadh".contains(word)) &&
                (selectedCountry.equals("All countries") || selectedCountry.equals("Saudi Arabia")) &&
                (selectedCategory.equals("All categories") || selectedCategory.equals("Education"));
        boolean second = ("accountant finance company kuwait".contains(word)) &&
                (selectedCountry.equals("All countries") || selectedCountry.equals("Kuwait")) &&
                (selectedCategory.equals("All categories") || selectedCategory.equals("Finance"));
        boolean third = ("nurse hospital dubai".contains(word)) &&
                (selectedCountry.equals("All countries") || selectedCountry.equals("UAE")) &&
                (selectedCategory.equals("All categories") || selectedCategory.equals("Healthcare"));
        job1.setEnabled(first); apply1.setEnabled(first); details1.setEnabled(first);
        job2.setEnabled(second); apply2.setEnabled(second); details2.setEnabled(second);
        job3.setEnabled(third); apply3.setEnabled(third); details3.setEnabled(third);
        result.setText(((first ? 1 : 0) + (second ? 1 : 0) + (third ? 1 : 0)) + " matching results");
    }//GEN-LAST:event_searchActionPerformed

    private void apply1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apply1ActionPerformed
        JOptionPane.showMessageDialog(this, "Application submitted for English Teacher.");
    }//GEN-LAST:event_apply1ActionPerformed

    private void details1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_details1ActionPerformed
        JOptionPane.showMessageDialog(this, "English Teacher - Sample School - Saudi Arabia, Riyadh");
    }//GEN-LAST:event_details1ActionPerformed

    private void apply2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apply2ActionPerformed
        JOptionPane.showMessageDialog(this, "Application submitted for Accountant.");
    }//GEN-LAST:event_apply2ActionPerformed

    private void details2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_details2ActionPerformed
        JOptionPane.showMessageDialog(this, "Accountant - Sample Company - Kuwait, Kuwait City");
    }//GEN-LAST:event_details2ActionPerformed

    private void apply3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apply3ActionPerformed
        JOptionPane.showMessageDialog(this, "Application submitted for Nurse.");
    }//GEN-LAST:event_apply3ActionPerformed

    private void details3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_details3ActionPerformed
        JOptionPane.showMessageDialog(this, "Nurse - Sample Hospital - UAE, Dubai");
    }//GEN-LAST:event_details3ActionPerformed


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
                new JobsFrame().setVisible(true);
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
    private javax.swing.JButton profile;
    private javax.swing.JLabel lblKeyword;
    private javax.swing.JTextField keyword;
    private javax.swing.JLabel lblCountry;
    private javax.swing.JComboBox<String> country;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JComboBox<String> category;
    private javax.swing.JButton search;
    private javax.swing.JLabel available;
    private javax.swing.JLabel result;
    private javax.swing.JLabel job1;
    private javax.swing.JLabel description1;
    private javax.swing.JButton apply1;
    private javax.swing.JButton details1;
    private javax.swing.JLabel job2;
    private javax.swing.JLabel description2;
    private javax.swing.JButton apply2;
    private javax.swing.JButton details2;
    private javax.swing.JLabel job3;
    private javax.swing.JLabel description3;
    private javax.swing.JButton apply3;
    private javax.swing.JButton details3;
    // End of variables declaration//GEN-END:variables
}
