package ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard(){

        setTitle("Admin Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(0,176,155), new Color(150,201,61));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(4,1,20,20));

        JButton register = ModernUI.btn("Register Voter", new Color(52,152,219));
        JButton election = ModernUI.btn("Election Settings", new Color(155,89,182));
        JButton candidate = ModernUI.btn("Add Candidate", new Color(241,196,15));
        JButton result = ModernUI.btn("View Results", new Color(46,204,113));

        card.add(register);
        card.add(election);
        card.add(candidate);
        card.add(result);

        bg.add(card);

        register.addActionListener(e -> new RegisterUI());
        election.addActionListener(e -> new ElectionUI());
        candidate.addActionListener(e -> new CandidateUI());
        result.addActionListener(e -> new ResultUI());

        setVisible(true);
        ModernUI.fade(this);
    }
}