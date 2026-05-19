package otp;

import javax.swing.*;

public class OTPService {

    public static String sendOTP(String email) {

        String otp = String.valueOf((int)(Math.random()*9000)+1000);

        // Popup instead of email
        JOptionPane.showMessageDialog(null,
            "OTP for " + email + " is: " + otp);

        return otp;
    }
}