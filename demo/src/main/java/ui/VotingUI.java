package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;
import face.FaceCapture;
import service.VotingService;

public class VotingUI extends JFrame {

    JTextField name,aadhaar,voter;
    JComboBox<String> candidateBox;
    JLabel faceLabel;
    VotingService service = new VotingService();

    public VotingUI(){

        setTitle("Voting");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(36,37,42), new Color(0,0,70));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(8,2,10,10));

        name=ModernUI.field();
        aadhaar=ModernUI.field();
        voter=ModernUI.field();

        candidateBox = new JComboBox<>();
        faceLabel = new JLabel();

        JButton scan = ModernUI.btn("Scan Face", new Color(52,152,219));
        JButton vote = ModernUI.btn("Vote", new Color(46,204,113));

        card.add(new JLabel("Name")); card.add(name);
        card.add(new JLabel("Aadhaar")); card.add(aadhaar);
        card.add(new JLabel("Voter ID")); card.add(voter);
        card.add(scan); card.add(faceLabel);
        card.add(new JLabel("Candidate")); card.add(candidateBox);
        card.add(new JLabel("")); card.add(vote);

        bg.add(card);

        loadCandidates();

        scan.addActionListener(e -> FaceCapture.captureWithPreview(faceLabel));
        vote.addActionListener(e -> vote());

        setVisible(true);
        ModernUI.fade(this);
    }

    void loadCandidates(){
        try{
            Connection c = DBConnection.getConnection();
            ResultSet rs = c.createStatement().executeQuery("SELECT name FROM candidates");
            while(rs.next()){
                candidateBox.addItem(rs.getString("name"));
            }
        }catch(Exception e){ e.printStackTrace(); }
    }

    void vote(){
        String res = service.vote(
                name.getText().trim(),
                aadhaar.getText().trim(),
                voter.getText().trim(),
                (String) candidateBox.getSelectedItem()
        );

        switch(res){
            case "SUCCESS": JOptionPane.showMessageDialog(this,"✅ Vote Cast"); break;
            case "FACE_FAIL": JOptionPane.showMessageDialog(this,"❌ Face Not Matched"); break;
            case "DETAILS_FAIL": JOptionPane.showMessageDialog(this,"❌ Invalid Details"); break;
            case "ALREADY_VOTED": JOptionPane.showMessageDialog(this,"⚠️ Already Voted"); break;
            case "ELECTION_CLOSED": JOptionPane.showMessageDialog(this,"🚫 Closed"); break;
            default: JOptionPane.showMessageDialog(this,"❌ Error");
        }
    }
}