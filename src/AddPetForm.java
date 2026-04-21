import javax.swing.*;
import java.sql.*;

public class AddPetForm extends JFrame {

    JTextField nameField, breedField, ageField;
    JButton addBtn;

    public AddPetForm() {
        setTitle("Add Pet");
        setSize(300, 250);
        setLayout(null);

        JLabel name = new JLabel("Pet Name:");
        name.setBounds(20, 20, 100, 25);
        add(name);

        nameField = new JTextField();
        nameField.setBounds(120, 20, 120, 25);
        add(nameField);

        JLabel breed = new JLabel("Breed:");
        breed.setBounds(20, 60, 100, 25);
        add(breed);

        breedField = new JTextField();
        breedField.setBounds(120, 60, 120, 25);
        add(breedField);

        JLabel age = new JLabel("Age:");
        age.setBounds(20, 100, 100, 25);
        add(age);

        ageField = new JTextField();
        ageField.setBounds(120, 100, 120, 25);
        add(ageField);

        addBtn = new JButton("Add");
        addBtn.setBounds(100, 150, 80, 30);
        add(addBtn);

        // Button action
        addBtn.addActionListener(e -> addPet());

        setVisible(true);
    }

    private void addPet() {
        try {
            // ✅ DRIVER LINE (IMPORTANT)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ CONNECTION
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pet_adoption",
                "root",
                "Achuu&akk@2006"   // 👉 change to your MySQL password
            );

            String query = "INSERT INTO pets(name, breed, age, status) VALUES (?, ?, ?, 'Available')";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, nameField.getText());
            pst.setString(2, breedField.getText());
            pst.setInt(3, Integer.parseInt(ageField.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Pet Added Successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}