import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewPetsForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton updateBtn, deleteBtn;

    public ViewPetsForm() {
        setTitle("View Pets");
        setSize(600, 350);
        setLayout(null);

        // ✅ Prevent editing Pet ID
        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return column != 0;
            }
        };

        table = new JTable(model);

        model.addColumn("Pet ID");
        model.addColumn("Name");
        model.addColumn("Breed");
        model.addColumn("Age");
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

        loadPets();

        updateBtn.addActionListener(e -> updatePet());
        deleteBtn.addActionListener(e -> deletePet());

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

    private void loadPets() {
        try {
            model.setRowCount(0);

            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM pets");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("pet_id"),
                    rs.getString("name"),
                    rs.getString("breed"),
                    rs.getInt("age"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    private void updatePet() {
        try {
            // ✅ FIX: commit table edits
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            String name = model.getValueAt(row, 1).toString();
            String breed = model.getValueAt(row, 2).toString();
            int age = Integer.parseInt(model.getValueAt(row, 3).toString());
            String status = model.getValueAt(row, 4).toString();

            Connection con = getConnection();

            String query = "UPDATE pets SET name=?, breed=?, age=?, status=? WHERE pet_id=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, breed);
            pst.setInt(3, age);
            pst.setString(4, status);
            pst.setInt(5, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Update Failed!");
            }

            loadPets();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    private void deletePet() {
        try {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());

            Connection con = getConnection();

            // ✅ Delete from adoption first (foreign key fix)
            PreparedStatement pst1 = con.prepareStatement("DELETE FROM adoption WHERE pet_id=?");
            pst1.setInt(1, id);
            pst1.executeUpdate();

            // ✅ Then delete pet
            PreparedStatement pst2 = con.prepareStatement("DELETE FROM pets WHERE pet_id=?");
            pst2.setInt(1, id);
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Deleted Successfully!");
            loadPets();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}