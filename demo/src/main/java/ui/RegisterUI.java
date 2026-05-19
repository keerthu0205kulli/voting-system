package ui;

import javax.swing.*;
import java.awt.*;
import face.FaceCapture;
import service.RegisterService;
import face.FaceRegisterService;

public class RegisterUI extends JFrame {

    JTextField fname,lname,aadhaar,epic,email;
    JLabel faceLabel;

    public RegisterUI(){

        setTitle("Register");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bg = ModernUI.gradient(new Color(255,153,102), new Color(255,94,98));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        JPanel card = ModernUI.card(new GridLayout(8,2,10,10));

        fname=ModernUI.field();
        lname=ModernUI.field();
        aadhaar=ModernUI.field();
        epic=ModernUI.field();
        email=ModernUI.field();

        faceLabel = new JLabel();

        JButton cap = ModernUI.btn("Capture Face", new Color(231,76,60));
        JButton reg = ModernUI.btn("Register", new Color(46,204,113));

        card.add(new JLabel("First Name")); card.add(fname);
        card.add(new JLabel("Last Name")); card.add(lname);
        card.add(new JLabel("Aadhaar")); card.add(aadhaar);
        card.add(new JLabel("Voter ID")); card.add(epic);
        card.add(new JLabel("Email")); card.add(email);
        card.add(cap); card.add(faceLabel);
        card.add(new JLabel("")); card.add(reg);

        bg.add(card);

        cap.addActionListener(e -> FaceCapture.captureWithPreview(faceLabel));
        reg.addActionListener(e -> register());

        setVisible(true);
        ModernUI.fade(this);
    }

    void register(){
        try{
            RegisterService service = new RegisterService();
            int userId = service.registerUser(
                    fname.getText(),lname.getText(),
                    aadhaar.getText(),epic.getText(),email.getText());

            if(userId==-1){
                JOptionPane.showMessageDialog(this,"Failed ❌");
                return;
            }

            FaceRegisterService.register(userId);
            JOptionPane.showMessageDialog(this,"Success ✅");

        }catch(Exception e){ e.printStackTrace(); }
    }
}