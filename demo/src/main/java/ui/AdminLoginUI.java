package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class AdminLoginUI extends JFrame {

    public AdminLoginUI(){

        setTitle("Admin Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(58,123,213), new Color(0,210,255));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(3,2,10,10));

        JTextField user = ModernUI.field();
        JPasswordField pass = new JPasswordField();
        JButton login = ModernUI.btn("Login", new Color(52,152,219));

        card.add(new JLabel("Username")); card.add(user);
        card.add(new JLabel("Password")); card.add(pass);
        card.add(new JLabel("")); card.add(login);

        bg.add(card);

        login.addActionListener(e -> {
            try{
                Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT * FROM admin WHERE username=? AND password=?");
                ps.setString(1,user.getText());
                ps.setString(2,new String(pass.getPassword()));

                ResultSet rs = ps.executeQuery();

                if(rs.next()){
                    new AdminDashboard();
                    dispose();
                }else{
                    JOptionPane.showMessageDialog(this,"Invalid ❌");
                }
            }catch(Exception ex){ ex.printStackTrace(); }
        });

        setVisible(true);
        ModernUI.fade(this);
    }
}