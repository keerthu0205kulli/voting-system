package service;

import java.sql.*;
import db.DBConnection;
import java.security.MessageDigest;

public class RegisterService {

    private String hash(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(data.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : bytes)
                sb.append(String.format("%02x", b));

            return sb.toString();

        } catch (Exception e) {
            return null;
        }
    }

    public int registerUser(String fname, String lname,
                            String aadhaar, String epicId, String email) {

        try {
            Connection c = DBConnection.getConnection();

            // 🔐 VALIDATIONS
            if (!aadhaar.matches("\\d{12}")) {
                System.out.println("Invalid Aadhaar");
                return -1;
            }

            if (!epicId.matches("[A-Z]{3}\\d{7}")) {
                System.out.println("Invalid EPIC");
                return -1;
            }

            epicId = epicId.toUpperCase();

            String ha = hash(aadhaar);
            String he = hash(epicId);

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO users(fname,lname,aadhaar_hash,epic_hash,email) VALUES(?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, fname);
            ps.setString(2, lname);
            ps.setString(3, ha);
            ps.setString(4, he);
            ps.setString(5, email);

            int rows = ps.executeUpdate();

            if (rows == 0) return -1;

            // 🔥 GET GENERATED USER ID
            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int userId = rs.getInt(1);
                System.out.println("User Registered ID: " + userId);
                return userId;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate Entry ❌");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}