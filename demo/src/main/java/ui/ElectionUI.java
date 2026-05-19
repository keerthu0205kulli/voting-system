package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import db.DBConnection;

public class ElectionUI extends JFrame {

    public ElectionUI(){

        setTitle("Election Settings");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // 🌈 Background
        JPanel bg = ModernUI.gradient(new Color(0,180,219), new Color(0,131,176));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        // 🎯 Card
        JPanel card = ModernUI.card(new GridLayout(4,2,15,15));

        JTextField name = ModernUI.field();

        // 🔥 DATE TIME PICKER (IMPORTANT FIX)
        JSpinner startSpinner = new JSpinner(
                new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE));
        JSpinner endSpinner = new JSpinner(
                new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE));

        // Format display
        JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startSpinner, "yyyy-MM-dd HH:mm:ss");
        JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endSpinner, "yyyy-MM-dd HH:mm:ss");

        startSpinner.setEditor(startEditor);
        endSpinner.setEditor(endEditor);

        JButton save = ModernUI.btn("Save", new Color(52,152,219));

        // UI Layout
        card.add(new JLabel("Election Name")); card.add(name);
        card.add(new JLabel("Start Time")); card.add(startSpinner);
        card.add(new JLabel("End Time")); card.add(endSpinner);
        card.add(new JLabel("")); card.add(save);

        bg.add(card);

        // 🔥 SAVE LOGIC (FORMAT SAFE)
        save.addActionListener(e -> {
            try{
                Connection c = DBConnection.getConnection();

                PreparedStatement ps = c.prepareStatement(
                "INSERT INTO election(name,start_time,end_time) VALUES(?,?,?)");

                Date startDate = (Date) startSpinner.getValue();
                Date endDate = (Date) endSpinner.getValue();

                ps.setString(1, name.getText());
                ps.setTimestamp(2, new Timestamp(startDate.getTime()));
                ps.setTimestamp(3, new Timestamp(endDate.getTime()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,"Saved ✅");

            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,"Error ❌");
            }
        });

        setVisible(true);
        ModernUI.fade(this);
    }
}