import javax.swing.*;
import java.awt.*;
import ui.*;

public class MainApp extends JFrame {

    public MainApp(){

        setTitle("Smart Voting System 🗳️");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(255,94,98), new Color(255,195,113));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(2,1,20,20));

        JButton admin = ModernUI.btn("👨‍💼 Admin", new Color(52,152,219));
        JButton vote = ModernUI.btn("🗳️ Vote", new Color(46,204,113));

        card.add(admin);
        card.add(vote);
        bg.add(card);

        admin.addActionListener(e -> new ui.AdminLoginUI());
        vote.addActionListener(e -> new ui.VotingUI());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        ModernUI.fade(this);
    }

    public static void main(String[] args){
        new MainApp();
    }
}