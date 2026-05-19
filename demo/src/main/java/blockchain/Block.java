package blockchain;

import java.security.MessageDigest;

public class Block {

    public String data;
    public String prevHash;
    public String hash;

    public Block(String data, String prevHash){
        this.data = data;
        this.prevHash = prevHash;
        this.hash = generateHash();
    }

    public String generateHash(){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String txt = data + prevHash;
            byte[] bytes = md.digest(txt.getBytes());

            StringBuilder sb = new StringBuilder();
            for(byte b: bytes){
                sb.append(String.format("%02x",b));
            }
            return sb.toString();

        }catch(Exception e){ return ""; }
    }
}