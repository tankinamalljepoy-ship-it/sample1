package annsstyles;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class LOGIN extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LOGIN.class.getName());
    private boolean passwordVisible = false;
    
    public LOGIN() {
        initComponents();
        setTitle("Ann's Styles");
        setResizable(false);
        setSize(new java.awt.Dimension(800, 587));
        setLocationRelativeTo(null);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        forgot1 = new javax.swing.JLabel();
        none = new javax.swing.JLabel();
        btnlogin = new javax.swing.JButton();
        eye = new javax.swing.JLabel();
        txtpass = new javax.swing.JPasswordField();
        txtuser = new javax.swing.JTextField();
        cover = new javax.swing.JLabel();
        jPasswordField2 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        forgot1.setBackground(new java.awt.Color(122, 0, 75));
        forgot1.setFont(new java.awt.Font("Segoe UI", 1, 8)); // NOI18N
        forgot1.setText("Forgot Password?");
        forgot1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                forgot1MouseClicked(evt);
            }
        });
        getContentPane().add(forgot1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, 70, 20));

        none.setBackground(new java.awt.Color(122, 0, 75));
        none.setFont(new java.awt.Font("Verdana", 1, 8)); // NOI18N
        none.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                noneMouseClicked(evt);
            }
        });
        getContentPane().add(none, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 300, 160, 20));

        btnlogin.setBackground(new java.awt.Color(122, 0, 75));
        btnlogin.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnlogin.setForeground(new java.awt.Color(255, 204, 255));
        btnlogin.setText("LOGIN");
        btnlogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnloginActionPerformed(evt);
            }
        });
        getContentPane().add(btnlogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 330, -1, -1));

        eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/close.png"))); // NOI18N
        eye.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                eyeMouseClicked(evt);
            }
        });
        getContentPane().add(eye, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 260, -1, 50));

        txtpass.setBackground(new java.awt.Color(255, 234, 234));
        txtpass.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        txtpass.setToolTipText("");
        txtpass.setBorder(null);
        txtpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpassActionPerformed(evt);
            }
        });
        getContentPane().add(txtpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 270, 200, 30));

        txtuser.setBackground(new java.awt.Color(255, 234, 234));
        txtuser.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        txtuser.setBorder(null);
        txtuser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtuserActionPerformed(evt);
            }
        });
        getContentPane().add(txtuser, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, 200, 30));

        cover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/cover.png"))); // NOI18N
        getContentPane().add(cover, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPasswordField2.setText("jPasswordField2");
        getContentPane().add(jPasswordField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 380, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtpassActionPerformed

    private void txtuserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtuserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtuserActionPerformed

    private void btnloginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnloginActionPerformed
        if (txtuser.getText().equals("") || txtpass.getText().equals("")){
        none.setForeground(Color.red);
        none.setText("Username/Password Empty!");
        none.setFont(new java.awt.Font("Segoe UI", 1, 8));
        return;
    }

    try (Connection conn = connect.getConnection()) {

        String sql = "SELECT * FROM users_tbl WHERE userName=? AND userPass=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, txtuser.getText());
        pst.setString(2, String.valueOf(txtpass.getPassword()));
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String role = rs.getString("role").trim().toLowerCase();

        switch (role) {
            case "system administrator":
                new DASHADMIN().setVisible(true);
                break;
            case "staff":
                new DASHSTAFF().setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(this, "Unknown role: " + role);
                return;
        }

            this.dispose(); 

        } else {
            JOptionPane.showMessageDialog(this, "Invalid login");
        }

        rs.close();
        pst.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnloginActionPerformed

    private void noneMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_noneMouseClicked
        
    }//GEN-LAST:event_noneMouseClicked

    private void forgot1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_forgot1MouseClicked
        CPASS resetDialog = new CPASS(this, true);
        resetDialog.setVisible(true);
    }//GEN-LAST:event_forgot1MouseClicked

    private void eyeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_eyeMouseClicked
        if(passwordVisible){
            txtpass.setEchoChar('•');
            eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/close.png")));
            passwordVisible = false;
        } else {
            txtpass.setEchoChar((char)0);
            eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/open.png")));
            passwordVisible = true;
        }
    }//GEN-LAST:event_eyeMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new LOGIN().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnlogin;
    private javax.swing.JLabel cover;
    private javax.swing.JLabel eye;
    private javax.swing.JLabel forgot1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JLabel none;
    private javax.swing.JPasswordField txtpass;
    private javax.swing.JTextField txtuser;
    // End of variables declaration//GEN-END:variables
}
