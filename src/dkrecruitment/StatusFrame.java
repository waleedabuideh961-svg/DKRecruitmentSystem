package dkrecruitment;

import javax.swing.JOptionPane;

public class StatusFrame extends javax.swing.JFrame {


    public StatusFrame() {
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
        candidates = new javax.swing.JButton();
        lblCandidate = new javax.swing.JLabel();
        candidate = new javax.swing.JTextField();
        lblVacancy = new javax.swing.JLabel();
        vacancy = new javax.swing.JTextField();
        lblStage = new javax.swing.JLabel();
        stage = new javax.swing.JComboBox<String>();
        lblInterview = new javax.swing.JLabel();
        interview = new javax.swing.JTextField();
        lblNotes = new javax.swing.JLabel();
        scrollNotes = new javax.swing.JScrollPane();
        notes = new javax.swing.JTextArea();
        stageTitle = new javax.swing.JLabel();
        stage1 = new javax.swing.JLabel();
        stage2 = new javax.swing.JLabel();
        stage3 = new javax.swing.JLabel();
        stage4 = new javax.swing.JLabel();
        stage5 = new javax.swing.JLabel();
        stage6 = new javax.swing.JLabel();
        stage7 = new javax.swing.JLabel();
        stage8 = new javax.swing.JLabel();
        stage9 = new javax.swing.JLabel();
        save = new javax.swing.JButton();
        cancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Update Application Status");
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
        heading.setText("Update Application Status");
        heading.setFont(new java.awt.Font("Tahoma", 1, 24));
        heading.setForeground(new java.awt.Color(18, 53, 89));
        subtitle.setText("Follow the application until the recruitment is completed");
        candidates.setText("Candidates");
        candidates.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                candidatesActionPerformed(evt);
            }
        });
        lblCandidate.setText("Candidate Name");
        candidate.setText("Ahmad Ali");
        candidate.setEditable(false);
        lblVacancy.setText("Company and Vacancy");
        vacancy.setText("Sample Company - Accountant");
        vacancy.setEditable(false);
        lblStage.setText("Recruitment Stage");
        stage.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Registration and CV", "Company Request", "Screening", "Contacting Candidate", "Interview Scheduling", "Selection and Acceptance", "Documentation and Visa", "Travel Arrangements", "Completion" }));
        lblInterview.setText("Interview Date (DD/MM/YYYY)");
        lblNotes.setText("Notes");
        notes.setLineWrap(true);
        notes.setWrapStyleWord(true);
        notes.setRows(3);
        notes.setColumns(20);
        scrollNotes.setViewportView(notes);
        stageTitle.setText("Recruitment Stages");
        stageTitle.setFont(new java.awt.Font("Tahoma", 1, 16));
        stageTitle.setForeground(new java.awt.Color(18, 53, 89));
        stage1.setText("1. Registration and CV");
        stage2.setText("2. Company Request");
        stage3.setText("3. Screening");
        stage4.setText("4. Contacting Candidate");
        stage5.setText("5. Interview Scheduling");
        stage6.setText("6. Selection and Acceptance");
        stage7.setText("7. Documentation and Visa");
        stage8.setText("8. Travel Arrangements");
        stage9.setText("9. Completion");
        save.setText("Save Status");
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
                .addGroup(layout.createSequentialGroup().addGap(360).addComponent(candidates, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 285, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblCandidate, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(candidate, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblVacancy, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(vacancy, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblStage, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(stage, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblInterview, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(interview, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 356, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stageTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage1, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage2, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage3, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage4, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage5, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage6, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage7, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage8, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(468).addComponent(stage9, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 24, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 621, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(181).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 499, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12).addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 513, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(14).addComponent(brand, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 516, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 521, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(19).addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 521, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(heading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 466, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(106).addComponent(subtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 441, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(candidates, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 520, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(147).addComponent(lblCandidate, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 402, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(170).addComponent(candidate, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 369, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(210).addComponent(lblVacancy, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 339, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(233).addComponent(vacancy, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 306, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(273).addComponent(lblStage, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 276, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(296).addComponent(stage, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 243, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(336).addComponent(lblInterview, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 213, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(359).addComponent(interview, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 180, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(399).addComponent(lblNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 150, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(422).addComponent(scrollNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 73, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(147).addComponent(stageTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 398, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(180).addComponent(stage1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 361, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(214).addComponent(stage2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 327, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(248).addComponent(stage3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 293, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(282).addComponent(stage4, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 259, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(316).addComponent(stage5, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 225, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(350).addComponent(stage6, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 191, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(384).addComponent(stage7, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 157, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(418).addComponent(stage8, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 123, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(452).addComponent(stage9, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 89, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(520).addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 18, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(521).addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutActionPerformed

    private void candidatesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_candidatesActionPerformed
        new SearchFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_candidatesActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        JOptionPane.showMessageDialog(this, "Status saved: " + stage.getSelectedItem());
    }//GEN-LAST:event_saveActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        new SearchFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_cancelActionPerformed

    public void setCandidate(String name) {
        candidate.setText(name);
    }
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
                new StatusFrame().setVisible(true);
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
    private javax.swing.JButton candidates;
    private javax.swing.JLabel lblCandidate;
    private javax.swing.JTextField candidate;
    private javax.swing.JLabel lblVacancy;
    private javax.swing.JTextField vacancy;
    private javax.swing.JLabel lblStage;
    private javax.swing.JComboBox<String> stage;
    private javax.swing.JLabel lblInterview;
    private javax.swing.JTextField interview;
    private javax.swing.JLabel lblNotes;
    private javax.swing.JScrollPane scrollNotes;
    private javax.swing.JTextArea notes;
    private javax.swing.JLabel stageTitle;
    private javax.swing.JLabel stage1;
    private javax.swing.JLabel stage2;
    private javax.swing.JLabel stage3;
    private javax.swing.JLabel stage4;
    private javax.swing.JLabel stage5;
    private javax.swing.JLabel stage6;
    private javax.swing.JLabel stage7;
    private javax.swing.JLabel stage8;
    private javax.swing.JLabel stage9;
    private javax.swing.JButton save;
    private javax.swing.JButton cancel;
    // End of variables declaration//GEN-END:variables
}
