package annsstyles;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class USER extends javax.swing.JPanel {

    public USER() {
        initComponents();
        loadUsers();
    }
    
    private void loadUsers() {
    DefaultTableModel model = (DefaultTableModel) tbluser.getModel();
    model.setRowCount(0); 

    try (Connection conn = connector.getConnection()) {
        String sql = "SELECT userID, userName, fullName, role FROM users_tbl";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            String username = rs.getString("userName");
            String fullName = rs.getString("fullName");
            String role = rs.getString("role");

            model.addRow(new Object[]{username, fullName, role});
        }

        rs.close();
        pst.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnadd = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbluser = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(236, 224, 211));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnadd.setText("Add");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });
        jPanel1.add(btnadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 40, -1, -1));

        edit.setText("Edit");
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        jPanel1.add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 40, -1, -1));

        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        jPanel1.add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 40, -1, -1));

        tbluser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Username", "Name", "Role"
            }
        ));
        jScrollPane1.setViewportView(tbluser);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 1030, 490));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        JTextField usernameField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Admin","Staff","Customer"});

        Object[] message = {
            "Username:", usernameField,
            "First Name:", firstNameField,
            "Last Name:", lastNameField,
            "Password:", passwordField,
            "Role:", roleCombo
        };

        int option = JOptionPane.showConfirmDialog(
            this, message, "Add New User", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String role = (String) roleCombo.getSelectedItem();

            if(username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            String fullName = firstName + " " + lastName;

            try (Connection conn = connector.getConnection()) {
                String sql = "INSERT INTO users_tbl(userName, fullName, userpass, role) VALUES(?,?,?,?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, username);
                pst.setString(2, fullName);
                pst.setString(3, password);
                pst.setString(4, role);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "User added successfully!");
                loadUsers();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error adding user: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnaddActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        int selectedRow = tbluser.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit!");
            return;
        }

        String username = (String) tbluser.getValueAt(selectedRow, 0);
        String fullName = (String) tbluser.getValueAt(selectedRow, 1);
        String currentRole = (String) tbluser.getValueAt(selectedRow, 2);

        String firstName = fullName.contains(" ") ? fullName.split(" ")[0] : fullName;
        String lastName = fullName.contains(" ") ? fullName.split(" ")[1] : "";

        JTextField usernameField = new JTextField(username);
        JTextField firstNameField = new JTextField(firstName);
        JTextField lastNameField = new JTextField(lastName);
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Admin","Staff","Customer"});
        roleCombo.setSelectedItem(currentRole);

        Object[] message = {
            "Username:", usernameField,
            "First Name:", firstNameField,
            "Last Name:", lastNameField,
            "Role:", roleCombo
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Edit User", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String newUsername = usernameField.getText().trim();
            String newFirstName = firstNameField.getText().trim();
            String newLastName = lastNameField.getText().trim();
            String newRole = (String) roleCombo.getSelectedItem();
            String newFullName = newFirstName + " " + newLastName;

            if(newUsername.isEmpty() || newFirstName.isEmpty() || newLastName.isEmpty()){
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            try (Connection conn = connector.getConnection()) {
                String sql = "UPDATE users_tbl SET userName=?, fullName=?, role=? WHERE userName=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, newUsername);
                pst.setString(2, newFullName);
                pst.setString(3, newRole);
                pst.setString(4, username);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "User updated successfully!");
                loadUsers();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error updating user: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_editActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        int selectedRow = tbluser.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete!");
            return;
        }

        String username = (String) tbluser.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete user '" + username + "'?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = connector.getConnection()) {
                String sql = "DELETE FROM users_tbl WHERE username=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, username);
                int affectedRows = pst.executeUpdate();
                if (affectedRows > 0) {
                    JOptionPane.showMessageDialog(null, "User deleted successfully!");
                    loadUsers(); // refresh table
                } else {
                    JOptionPane.showMessageDialog(null, "User not found!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error deleting user: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btndeleteActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton edit;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbluser;
    // End of variables declaration//GEN-END:variables
}
