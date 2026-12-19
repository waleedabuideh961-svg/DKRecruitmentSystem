package dkrecruitment;

import javax.swing.JOptionPane;

public class SearchFrame extends javax.swing.JFrame {

    String[][] sampleCandidates = {
        {"Ahmad Ali", "Accounting", "Bachelor", "3"},
        {"Sara Omar", "English", "Bachelor", "4"},
        {"Omar Khaled", "Nursing", "Diploma", "2"}
    };

    public SearchFrame() {
        initComponents();
        setLocationRelativeTo(null);
        scrollCandidates.setColumnHeaderView(candidates.getTableHeader());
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
        applications = new javax.swing.JButton();
        lblSpecialization = new javax.swing.JLabel();
        specialization = new javax.swing.JTextField();
        lblQualification = new javax.swing.JLabel();
        qualification = new javax.swing.JComboBox<String>();
        lblExperience = new javax.swing.JLabel();
        experience = new javax.swing.JTextField();
        lblKeyword = new javax.swing.JLabel();
        keyword = new javax.swing.JTextField();
        search = new javax.swing.JButton();
        matching = new javax.swing.JLabel();
        scrollCandidates = new javax.swing.JScrollPane();
        candidates = new javax.swing.JTable();
        viewCV = new javax.swing.JButton();
        contact = new javax.swing.JButton();
        recommend = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Search for Candidates");
        setResizable(false);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dkrecruitment/logo.png")));
        brand.setText("DK Recruitment");
        brand.setFont(new java.awt.Font("Tahoma", 1, 18));
        brand.setForeground(new java.awt.Color(18, 53, 89));
        role.setText("DK Employee");
        role.setFont(new java.awt.Font("Tahoma", 1, 13));
        logout.setText("Log Out");
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });
        heading.setText("Search for Candidates");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Find suitable candidates for company requests");
        applications.setText("Applications");
        applications.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                applicationsActionPerformed(evt);
            }
        });
        lblSpecialization.setText("Specialization");
        lblQualification.setText("Qualification");
        qualification.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Any qualification", "High School", "Diploma", "Bachelor", "Master", "PhD" }));
        lblExperience.setText("Min. Years of Experience");
        experience.setText("0");
        lblKeyword.setText("Keyword");
        search.setText("Search");
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        matching.setText("Matching Candidates");
        matching.setFont(new java.awt.Font("Tahoma", 1, 16));
        matching.setForeground(new java.awt.Color(18, 53, 89));
        candidates.setRowHeight(34);
        candidates.setModel(new javax.swing.table.DefaultTableModel(new Object[][] { {"Ahmad Ali", "Accounting", "Bachelor", "3"}, {"Sara Omar", "English", "Bachelor", "4"}, {"Omar Khaled", "Nursing", "Diploma", "2"} }, new String[] { "Name", "Specialization", "Qualification", "Experience (years)" }) {
            public boolean isCellEditable(int row, int column) { return false; }
        });
        scrollCandidates.setViewportView(candidates);
        viewCV.setText("View CV");
        viewCV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewCVActionPerformed(evt);
            }
        });
        contact.setText("Contact");
        contact.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactActionPerformed(evt);
            }
        });
        recommend.setText("Recommend");
        recommend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                recommendActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 835, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(76).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 564, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(630).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 130, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(785).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 20, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 852, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 852, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(495).addComponent(applications, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 676, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 676, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(235).addComponent(lblQualification, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 495, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(235).addComponent(qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 495, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 314, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(416).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 314, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(597).addComponent(lblKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 144, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(597).addComponent(keyword, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 144, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(767).addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(matching, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 26, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollCandidates, javax.swing.GroupLayout.PREFERRED_SIZE, 852, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(viewCV, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 748, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(164).addComponent(contact, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 608, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(304).addComponent(recommend, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 446, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 448, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 451, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 456, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 456, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 401, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 376, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(applications, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 455, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 339, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblQualification, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 339, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 339, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(experience, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(145).addComponent(lblKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 339, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(keyword, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(168).addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(219).addComponent(matching, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 261, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(252).addComponent(scrollCandidates, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 86, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(438).addComponent(viewCV, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 35, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(438).addComponent(contact, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 35, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(438).addComponent(recommend, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 35, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutActionPerformed

    private void applicationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_applicationsActionPerformed
        new StatusFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_applicationsActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        try {
            int years = Integer.parseInt(experience.getText().trim());
            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) candidates.getModel();
            model.setRowCount(0);
            for (String[] row : sampleCandidates) {
                if (row[1].toLowerCase().contains(specialization.getText().trim().toLowerCase()) &&
                    (qualification.getSelectedIndex() == 0 || row[2].equals(qualification.getSelectedItem())) &&
                    Integer.parseInt(row[3]) >= years &&
                    (row[0] + " " + row[1]).toLowerCase().contains(keyword.getText().trim().toLowerCase())) {
                    model.addRow(row);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter years as a number.");
        }
    }//GEN-LAST:event_searchActionPerformed

    private void viewCVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewCVActionPerformed
        if (candidates.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Select a candidate first.");
        } else {
            JOptionPane.showMessageDialog(this, "CV preview - sample candidate.");
        }
    }//GEN-LAST:event_viewCVActionPerformed

    private void contactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactActionPerformed
        if (candidates.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Select a candidate first.");
        } else {
            JOptionPane.showMessageDialog(this, "Contact request recorded.");
        }
    }//GEN-LAST:event_contactActionPerformed

    private void recommendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_recommendActionPerformed
        if (candidates.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Select a candidate first.");
        } else {
            JOptionPane.showMessageDialog(this, "Candidate recommended.");
            StatusFrame frame = new StatusFrame();
            frame.setCandidate(candidates.getValueAt(candidates.getSelectedRow(), 0).toString());
            frame.setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_recommendActionPerformed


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
                new SearchFrame().setVisible(true);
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
    private javax.swing.JButton applications;
    private javax.swing.JLabel lblSpecialization;
    private javax.swing.JTextField specialization;
    private javax.swing.JLabel lblQualification;
    private javax.swing.JComboBox<String> qualification;
    private javax.swing.JLabel lblExperience;
    private javax.swing.JTextField experience;
    private javax.swing.JLabel lblKeyword;
    private javax.swing.JTextField keyword;
    private javax.swing.JButton search;
    private javax.swing.JLabel matching;
    private javax.swing.JScrollPane scrollCandidates;
    private javax.swing.JTable candidates;
    private javax.swing.JButton viewCV;
    private javax.swing.JButton contact;
    private javax.swing.JButton recommend;
    // End of variables declaration//GEN-END:variables
}
