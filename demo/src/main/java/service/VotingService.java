package service;

import java.sql.*;
import db.DBConnection;
import java.security.MessageDigest;

import face.FaceRecognizerService;

public class VotingService {

    // 🔐 HASH FUNCTION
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

    // 🕒 🔥 NEW METHOD (ADDED ONLY)
    private boolean isElectionActive(Connection c) {
        try {
            PreparedStatement ps = c.prepareStatement(
                "SELECT start_time, end_time FROM election ORDER BY id DESC LIMIT 1"
            );

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return false;

            Timestamp start = rs.getTimestamp("start_time");
            Timestamp end = rs.getTimestamp("end_time");

            Timestamp now = new Timestamp(System.currentTimeMillis());

            return now.after(start) && now.before(end);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🗳️ VOTING METHOD
    public String vote(String name, String aadhaar,
                       String epicId, String candidate) {

        try {
            Connection c = DBConnection.getConnection();

            // 🔴 🔥 ADDED LINE ONLY
            if (!isElectionActive(c)) {
                return "ELECTION_CLOSED";
            }

            // 🔐 HASH USER INPUT
            String ha = hash(aadhaar);
            String he = hash(epicId.toUpperCase());

            // 🔍 VERIFY USER DETAILS
            PreparedStatement ps = c.prepareStatement(
                "SELECT id,fname,lname,voted FROM users WHERE aadhaar_hash=? AND epic_hash=?"
            );

            ps.setString(1, ha);
            ps.setString(2, he);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return "DETAILS_FAIL";
            }

            int userId = rs.getInt("id");

            // 🚫 CHECK ALREADY VOTED
            if (rs.getBoolean("voted")) {
                return "ALREADY_VOTED";
            }

            // 🎯 FACE MATCHING
            int success = 0;
            int attempts = 7;

            for (int i = 0; i < attempts; i++) {

                FaceRecognizerService.Result r =
                        FaceRecognizerService.recognize();

                if (r.label == -1) continue;

                System.out.println("Try " + i +
                        " -> ID: " + r.label +
                        " Confidence: " + r.confidence);

                if (r.label == userId && r.confidence < 70) {
                    success++;
                }

                if (success >= 4) break;
            }

            System.out.println("Final Match Count: " + success);

            if (success < 4) {
                return "FACE_FAIL";
            }

            // ✅ STORE VOTE
            PreparedStatement update = c.prepareStatement(
                "UPDATE users SET voted=true, vote=? WHERE id=?"
            );

            update.setString(1, candidate);
            update.setInt(2, userId);

            update.executeUpdate();

            return "SUCCESS";

        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR";
        }
    }
}