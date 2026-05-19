package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ModernUI {

    // 🌈 Gradient panel
    public static JPanel gradient(Color c1, Color c2) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,c1,getWidth(),getHeight(),c2);
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
    }

    // 🎯 Card (center box)
    public static JPanel card(LayoutManager layout){
        JPanel p = new JPanel(layout);
        p.setBackground(new Color(255,255,255,220));
        p.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        return p;
    }

    // 🔘 Button
    public static JButton btn(String text, Color color) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e){ b.setBackground(color.darker()); }
            public void mouseExited(MouseEvent e){ b.setBackground(color); }
        });
        return b;
    }

    // ✨ Text field
    public static JTextField field() {
        JTextField f = new JTextField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        return f;
    }

    // 🎬 Fade animation
    public static void fade(JFrame f){
        new Thread(() -> {
            try{
                f.setOpacity(0f);
                for(float i=0;i<=1;i+=0.05){
                    f.setOpacity(i);
                    Thread.sleep(15);
                }
            }catch(Exception e){}
        }).start();
    }
}