import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    JButton addPetBtn, adoptPetBtn, viewPetsBtn, viewAdoptBtn;

    public Dashboard() {
        setTitle("Pet Adoption System");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🌤️ Light background
        getContentPane().setBackground(new Color(245, 248, 250));

        // 🏷️ Title
        JLabel title = new JLabel("Pet Adoption Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(110, 20, 300, 30);
        add(title);

        // 🎯 Buttons

        addPetBtn = new JButton("➕ Add Pets");
        addPetBtn.setBounds(150, 80, 200, 40);
        styleButton(addPetBtn, new Color(102, 178, 255));

        adoptPetBtn = new JButton("❤️ Adopt Pet");
        adoptPetBtn.setBounds(150, 130, 200, 40);
        styleButton(adoptPetBtn, new Color(255, 153, 102));

        viewPetsBtn = new JButton("🐶 View Pets");
        viewPetsBtn.setBounds(150, 180, 200, 40);
        styleButton(viewPetsBtn, new Color(102, 204, 153));

        viewAdoptBtn = new JButton("📄 View Adoptions");
        viewAdoptBtn.setBounds(150, 230, 200, 40);
        styleButton(viewAdoptBtn, new Color(153, 153, 255));

        add(addPetBtn);
        add(adoptPetBtn);
        add(viewPetsBtn);
        add(viewAdoptBtn);

        // 🔗 Navigation
        addPetBtn.addActionListener(e -> new AddPetForm());
        adoptPetBtn.addActionListener(e -> new AdoptPetForm());
        viewPetsBtn.addActionListener(e -> new ViewPetsForm());
        viewAdoptBtn.addActionListener(e -> new ViewAdoptionForm());

        setLocationRelativeTo(null); // center screen
        setVisible(true);
    }

    // 🎨 Button styling method
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}