package annsstyles;
import java.awt.*;
import javax.swing.*;

public class DASHADMIN extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DASHADMIN.class.getName());
    private CardLayout cardLayout;
    
    public DASHADMIN() {
        initComponents();
        setTitle("Ann's Styles");
        setResizable(false);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        cardLayout = (CardLayout) card.getLayout();
        card.add(new DASHBOARD(), "DASH");
        card.add(new USER(), "USER");
        card.add(new SALES(), "SALES");
        card.add(new INVENTORY(), "INVEN");
        card.add(new REPORTS(), "REPS");
        card.add(new PRODUCTS(), "PROD");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        card = new javax.swing.JPanel();
        lbllabel = new javax.swing.JLabel();
        lbluser = new javax.swing.JLabel();
        lblrep = new javax.swing.JLabel();
        lblinv = new javax.swing.JLabel();
        lblprod = new javax.swing.JLabel();
        lblsales = new javax.swing.JLabel();
        lbldash = new javax.swing.JLabel();
        cover = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(237, 214, 212));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        card.setBackground(new java.awt.Color(236, 224, 211));
        card.setLayout(new java.awt.CardLayout());
        jPanel1.add(card, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 130, 1070, 600));

        lbllabel.setBackground(new java.awt.Color(236, 224, 211));
        lbllabel.setFont(new java.awt.Font("Georgia", 0, 36)); // NOI18N
        lbllabel.setForeground(new java.awt.Color(236, 224, 211));
        lbllabel.setText("Dashboard");
        jPanel1.add(lbllabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 31, -1, 50));

        lbluser.setBackground(new java.awt.Color(236, 224, 211));
        lbluser.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lbluser.setForeground(new java.awt.Color(236, 224, 211));
        lbluser.setText("User");
        lbluser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbluserMouseClicked(evt);
            }
        });
        jPanel1.add(lbluser, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 510, -1, -1));

        lblrep.setBackground(new java.awt.Color(236, 224, 211));
        lblrep.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lblrep.setForeground(new java.awt.Color(236, 224, 211));
        lblrep.setText("Reports");
        lblrep.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblrepMouseClicked(evt);
            }
        });
        jPanel1.add(lblrep, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, -1, -1));

        lblinv.setBackground(new java.awt.Color(236, 224, 211));
        lblinv.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lblinv.setForeground(new java.awt.Color(236, 224, 211));
        lblinv.setText("Inventory");
        lblinv.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblinvMouseClicked(evt);
            }
        });
        jPanel1.add(lblinv, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, -1, -1));

        lblprod.setBackground(new java.awt.Color(236, 224, 211));
        lblprod.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lblprod.setForeground(new java.awt.Color(236, 224, 211));
        lblprod.setText("Products");
        lblprod.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblprodMouseClicked(evt);
            }
        });
        jPanel1.add(lblprod, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, -1, -1));

        lblsales.setBackground(new java.awt.Color(236, 224, 211));
        lblsales.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lblsales.setForeground(new java.awt.Color(236, 224, 211));
        lblsales.setText("Sales");
        lblsales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblsalesMouseClicked(evt);
            }
        });
        jPanel1.add(lblsales, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, -1, -1));

        lbldash.setBackground(new java.awt.Color(236, 224, 211));
        lbldash.setFont(new java.awt.Font("Georgia", 0, 27)); // NOI18N
        lbldash.setForeground(new java.awt.Color(236, 224, 211));
        lbldash.setText("Dashboard");
        lbldash.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbldashMouseClicked(evt);
            }
        });
        jPanel1.add(lbldash, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, -1, -1));

        cover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/dash.png"))); // NOI18N
        jPanel1.add(cover, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1450, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lbluserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbluserMouseClicked
        cardLayout.show(card, "USER");
    }//GEN-LAST:event_lbluserMouseClicked

    private void lbldashMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbldashMouseClicked
        cardLayout.show(card, "DASH");
    }//GEN-LAST:event_lbldashMouseClicked

    private void lblsalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblsalesMouseClicked
        cardLayout.show(card, "SALES");
    }//GEN-LAST:event_lblsalesMouseClicked

    private void lblprodMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblprodMouseClicked
        cardLayout.show(card, "PROD");
    }//GEN-LAST:event_lblprodMouseClicked

    private void lblinvMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblinvMouseClicked
        cardLayout.show(card, "INVEN");
    }//GEN-LAST:event_lblinvMouseClicked

    private void lblrepMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblrepMouseClicked
        cardLayout.show(card, "REPS");
    }//GEN-LAST:event_lblrepMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new DASHADMIN().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel card;
    private javax.swing.JLabel cover;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lbldash;
    private javax.swing.JLabel lblinv;
    private javax.swing.JLabel lbllabel;
    private javax.swing.JLabel lblprod;
    private javax.swing.JLabel lblrep;
    private javax.swing.JLabel lblsales;
    private javax.swing.JLabel lbluser;
    // End of variables declaration//GEN-END:variables
}
