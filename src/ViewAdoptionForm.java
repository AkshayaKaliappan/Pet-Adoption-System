import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewAdoptionForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton updateBtn, deleteBtn;

    public ViewAdoptionForm() {
        setTitle("View Adoptions");
        setSize(600, 350);
        setLayout(null);

        // ✅ Prevent editing ID
        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return column != 0;
            }
        };

        table = new JTable(model);

        model.addColumn("Adoption ID");
        model.addColumn("User ID");
        model.addColumn("Pet ID");
        model.addColumn("Status");

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 540, 200);
        add(sp);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(150, 240, 100, 30);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(300, 240, 100, 30);
        add(deleteBtn);

        loadAdoptions();

        updateBtn.addActionListener(e -> updateAdoption());
        deleteBtn.addActionListener(e -> deleteAdoption());

        setVisible(true);
    }

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/pet_adoption",
            "root",
            "Achuu&akk@2006"
        );
    }

    private void loadAdoptions() {
        try {
            model.setRowCount(0);

            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM adoption");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("adoption_id"),
                    rs.getInt("user_id"),
                    rs.getInt("pet_id"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    private void updateAdoption() {
        try {
            // ✅ FIX: commit edit
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            int userId = Integer.parseInt(model.getValueAt(row, 1).toString());
            int petId = Integer.parseInt(model.getValueAt(row, 2).toString());
            String status = model.getValueAt(row, 3).toString();

            Connection con = getConnection();

            String query = "UPDATE adoption SET user_id=?, pet_id=?, status=? WHERE adoption_id=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, userId);
            pst.setInt(2, petId);
            pst.setString(3, status);
            pst.setInt(4, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Update Failed!");
            }

            loadAdoptions();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    private void deleteAdoption() {
        try {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());

            Connection con = getConnection();

            String query = "DELETE FROM adoption WHERE adoption_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Deleted Successfully!");
            loadAdoptions();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}