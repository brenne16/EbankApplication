package ga.aninf.ebank.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigInteger;
import java.security.SecureRandom;

@Component
public class AccountNumberGenerator {

    private static final Logger log = LoggerFactory.getLogger(AccountNumberGenerator.class);

    public static final int NUMBER_LENGTH = 11;

    private static final BigInteger MOD = BigInteger.valueOf(97);

    private final SecureRandom random = new SecureRandom();

    public String generateNumber() {
        StringBuilder sb = new StringBuilder(NUMBER_LENGTH);
        for (int i = 0; i < NUMBER_LENGTH; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public String computeKey(String number) {
        BigInteger n = new BigInteger(number);
        int key = 97 - n.mod(MOD).intValue();   // valeur dans 1..97
        return String.format("%02d", key);
    }

    /** Vérifie que la clé correspond bien au numéro. */
    public boolean isValid(String number, String key) {
        if (number == null || key == null) {
            return false;
        }
        try {
            BigInteger n = new BigInteger(number);
            int expected = 97 - n.mod(MOD).intValue();
            return String.format("%02d", expected).equals(key);
        } catch (NumberFormatException e) {
            log.error("Invalid number", e);
            return false;
        }
    }
}