import javax.swing.*;
import java.sql.*;

public class AdoptPetForm extends JFrame {

    JTextField userIdField, petIdField;
    JButton adoptBtn;

    public AdoptPetForm() {
        setTitle("Adopt Pet");
        setSize(300, 200);
        setLayout(null);

        JLabel userId = new JLabel("User ID:");
        userId.setBounds(20, 30, 100, 25);
        add(userId);

        userIdField = new JTextField();
        userIdField.setBounds(120, 30, 120, 25);
        add(userIdField);

        JLabel petId = new JLabel("Pet ID:");
        petId.setBounds(20, 70, 100, 25);
        add(petId);

        petIdField = new JTextField();
        petIdField.setBounds(120, 70, 120, 25);
        add(petIdField);

        adoptBtn = new JButton("Adopt");
        adoptBtn.setBounds(100, 110, 80, 30);
        add(adoptBtn);

        // Button action
        adoptBtn.addActionListener(e -> adoptPet());

        setVisible(true);
    }

    private void adoptPet() {
        try {
            // ✅ Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Connect to DB
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pet_adoption",
                "root",
                "Achuu&akk@2006"   // 👉 replace with your MySQL password
            );

            int userId = Integer.parseInt(userIdField.getText());
            int petId = Integer.parseInt(petIdField.getText());

            // 🔍 Check pet status
            String checkQuery = "SELECT status FROM pets WHERE pet_id = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, petId);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                String status = rs.getString("status");

                if (status.equalsIgnoreCase("Available")) {

                    // ✅ Insert adoption
                    String insertQuery = "INSERT INTO adoption(user_id, pet_id, status) VALUES (?, ?, 'Approved')";
                    PreparedStatement pst = con.prepareStatement(insertQuery);

                    pst.setInt(1, userId);
                    pst.setInt(2, petId);
                    pst.executeUpdate();

                    // ✅ Update pet status
                    String updateQuery = "UPDATE pets SET status = 'Adopted' WHERE pet_id = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                    updateStmt.setInt(1, petId);
                    updateStmt.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Adoption Request Sent!");

                } else {
                    JOptionPane.showMessageDialog(this, "Pet already adopted!");
                }

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Pet ID!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}