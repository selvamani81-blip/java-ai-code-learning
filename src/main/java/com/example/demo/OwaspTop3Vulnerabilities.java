package com.example.demo;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.function.BiPredicate;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Training sample showing the fixes for common OWASP Top 10 (2021) issues:
 *   A01:2021 - Broken Access Control
 *   A02:2021 - Cryptographic Failures
 *   A03:2021 - Injection (SQL Injection)
 *   A07:2021 - Identification and Authentication Failures
 *   A09:2021 - Security Logging and Monitoring Failures
 */
public class OwaspTop3Vulnerabilities {

    private static final System.Logger LOG =
            System.getLogger(OwaspTop3Vulnerabilities.class.getName());

    private static final String PBKDF2_ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int PBKDF2_ITERATIONS = 600_000;
    private static final int SALT_BYTES = 16;
    private static final int HASH_BITS = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    // A07:2021 - secrets come from the environment, never from source code.
    private static final String API_KEY = System.getenv("API_KEY");

    /** A03:2021 - user input is bound as a parameter, never concatenated into SQL. */
    public static List<User> findUserByName(
            Connection connection, String userName) throws SQLException {

        String sql = "SELECT username, email FROM users WHERE username = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, userName);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<User> users = new ArrayList<>();
                while (resultSet.next()) {
                    users.add(new User(
                            resultSet.getString("username"),
                            resultSet.getString("email")));
                }
                return users;
            }
        }
    }

    /**
     * A01:2021 - access is denied unless the policy explicitly allows it.
     *
     * @param canView server-side policy: (authenticatedUserId, requestedAccountId)
     * @throws SecurityException if the user may not view the account
     */
    public static void viewAccount(
            int authenticatedUserId, int requestedAccountId,
            BiPredicate<Integer, Integer> canView) {

        if (!canView.test(authenticatedUserId, requestedAccountId)) {
            LOG.log(System.Logger.Level.WARNING,
                    "Access denied: user {0} requested account {1}",
                    String.valueOf(authenticatedUserId),
                    String.valueOf(requestedAccountId));
            throw new SecurityException("Access denied");
        }
        System.out.println("Returning account: " + requestedAccountId);
    }

    /**
     * A02:2021 - salted PBKDF2 password hash.
     *
     * @return {@code iterations:salt:hash}, with salt and hash Base64 encoded
     */
    public static String hashPassword(String password) throws GeneralSecurityException {
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        Base64.Encoder encoder = Base64.getEncoder();
        return PBKDF2_ITERATIONS + ":" + encoder.encodeToString(salt) + ":"
                + encoder.encodeToString(pbkdf2(password, salt, PBKDF2_ITERATIONS));
    }

    /** Checks a password against a value produced by {@link #hashPassword}. */
    public static boolean verifyPassword(String password, String storedHash)
            throws GeneralSecurityException {

        String[] parts = storedHash.split(":");
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] actual = pbkdf2(password, decoder.decode(parts[1]), Integer.parseInt(parts[0]));
        return MessageDigest.isEqual(decoder.decode(parts[2]), actual);
    }

    private static byte[] pbkdf2(String password, byte[] salt, int iterations)
            throws GeneralSecurityException {

        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance(PBKDF2_ALGORITHM).generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword();
        }
    }

    public static void main(String[] args) {
        System.out.println("OWASP Top 10 remediation examples");
        System.out.println("API key configured: "
                + (API_KEY != null && !API_KEY.isEmpty()));

        viewAccount(1001, 2002, (user, account) -> user == 1001 && account == 2002);
    }
    
    /**
     * A03:2021 - Injection (SQL Injection)
     *
     * VULNERABLE: User input is concatenated directly into SQL.
     * This can allow an attacker to manipulate the SQL query.
     */
    public static List<User> findUserByNameVulnerable(
            Connection connection, String userName) throws SQLException {

        String sql = "SELECT username, email FROM users WHERE username = '"
                + userName + "'";

        try (java.sql.Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            List<User> users = new ArrayList<>();

            while (resultSet.next()) {
                users.add(new User(
                        resultSet.getString("username"),
                        resultSet.getString("email")));
            }

            return users;
        }
    }
    /**
     * A03:2021 - Injection (SQL Injection)
     *
     * VULNERABLE: User input is concatenated directly into SQL.
     * This can allow an attacker to manipulate the SQL query.
     */
    public static List<User> findUserByNameVulnerableNew(
            Connection connection, String userName) throws SQLException {

        String sql = "SELECT username, email FROM users WHERE username = '"
                + userName + "'";

        try (java.sql.Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            List<User> users = new ArrayList<>();

            while (resultSet.next()) {
                users.add(new User(
                        resultSet.getString("username"),
                        resultSet.getString("email")));
            }

            return users;
        }
    }
}
