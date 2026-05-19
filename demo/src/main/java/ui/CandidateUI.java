package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class CandidateUI extends JFrame {

    public CandidateUI(){

        setTitle("Add Candidate");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(142,45,226), new Color(74,0,224));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(2,2,15,15));

        JTextField name = ModernUI.field();
        JButton add = ModernUI.btn("Add", new Color(155,89,182));

        card.add(new JLabel("Candidate Name"));
        card.add(name);
        card.add(new JLabel(""));
        card.add(add);

        bg.add(card);

        add.addActionListener(e -> {
            try{
                Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO candidates(name) VALUES(?)");
                ps.setString(1,name.getText());
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,"Added ✅");
            }catch(Exception ex){ ex.printStackTrace(); }
        });

        setVisible(true);
        ModernUI.fade(this);
    }
}