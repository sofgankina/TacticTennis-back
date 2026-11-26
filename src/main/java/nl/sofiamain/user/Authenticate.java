package nl.sofiamain.user;

import lombok.extern.log4j.Log4j2;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Log4j2
public class Authenticate {
    public String hash(String username, String  password){
        log.debug("+hash(): username={}", username);
        String salt = "woiehwmklfjnbvnklkwqojfvhb";
        log.trace("Declaring variable tohash of class String and initializing it with value username+password+salt");
        String tohash = username+password+salt;

        MessageDigest md = null;
        try {
            log.trace("Initializing variable md with algorithm \"SHA-256\" of class MessageDigest");
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            log.error("cannot find algorith sha-256", e);
        }
        byte[] hashBytes = md.digest(tohash.getBytes(StandardCharsets.UTF_8));
        Number number = new BigInteger(1, hashBytes);
        String result = String.format("%064x", number);
        log.debug("-hash(): result={}", result);


        return result;
    }
}
