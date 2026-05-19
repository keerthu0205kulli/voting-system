package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class ResultUI extends JFrame {

    JTextArea area = new JTextArea();

    public ResultUI(){

        setTitle("Results");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(56,239,125), new Color(17,153,142));
        bg.setLayout(new BorderLayout());
        setContentPane(bg);

        area.setFont(new Font("Segoe UI", Font.BOLD, 18));
        area.setEditable(false);

        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        bg.add(sp, BorderLayout.CENTER);

        load();

        setVisible(true);
        ModernUI.fade(this);
    }

    void load(){
        try{
            Connection c = DBConnection.getConnection();
            ResultSet rs = c.createStatement().executeQuery(
                    "SELECT vote, COUNT(*) FROM users GROUP BY vote");

            while(rs.next()){
                area.append(rs.getString(1)+" : "+rs.getInt(2)+"\n");
            }
        }catch(Exception e){ e.printStackTrace(); }
    }
}