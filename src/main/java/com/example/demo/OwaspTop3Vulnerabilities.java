package com.example.demo;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * INTENTIONALLY VULNERABLE training sample.
 *
 * Demonstrates three OWASP Top 10 (2021) categories:
 *   A01:2021 - Broken Access Control
 *   A02:2021 - Cryptographic Failures
 *   A03:2021 - Injection (SQL Injection)
 *
 * Use only in an isolated local security-training project.
 * Do not deploy this code or connect it to production systems.
 */
public class OwaspTop3Vulnerabilities {

    // A02:2021 - Cryptographic Failures
    // Hard-coded secret: secrets should not be stored in source code.
    private static final String HARDCODED_API_KEY = "training-key-12345";

    /**
     * A03:2021 - Injection (SQL Injection)
     *
     * VULNERABLE: user input is concatenated directly into SQL.
     * An attacker could alter the meaning of the query.
     */
    public static void findUserByNameVulnerable(
            Connection connection, String userName) throws SQLException {

        String sql = "SELECT id, username, email FROM users WHERE username = '"
                + userName + "'";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                System.out.println(
                        resultSet.getInt("id") + " | "
                        + resultSet.getString("username") + " | "
                        + resultSet.getString("email"));
            }
        }
    }

    /**
     * A01:2021 - Broken Access Control (IDOR-style example)
     *
     * VULNERABLE: the method trusts the requested account ID and does not
     * verify that the authenticated user is allowed to view that account.
     */
    public static void viewAccountVulnerable(
            int authenticatedUserId, int requestedAccountId) {

        System.out.println("Authenticated user: " + authenticatedUserId);
        System.out.println("Returning account: " + requestedAccountId);
        // Missing authorization check:
        // requestedAccountId must be checked against the current user's
        // permissions before account data is returned.
    }

    /**
     * A02:2021 - Cryptographic Failures
     *
     * VULNERABLE: MD5 is not suitable for password storage.
     * Passwords should be hashed with a password-hashing algorithm such as
     * Argon2id, bcrypt, or PBKDF2, using an appropriate work factor and salt.
     */
    public static String hashPasswordWithMd5Vulnerable(String password)
            throws Exception {

        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));

        StringBuilder hex = new StringBuilder();
        for (byte value : digest) {
            hex.append(String.format("%02x", value & 0xff));
        }
        return hex.toString();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("OWASP Top 3 vulnerable training examples");
        System.out.println("Hard-coded API key present: "
                + !HARDCODED_API_KEY.isEmpty());

        System.out.println("MD5 password hash (training only): "
                + hashPasswordWithMd5Vulnerable("ExamplePassword123"));

        viewAccountVulnerable(1001, 2002);

        System.out.println();
        System.out.println("SQL injection example is in "
                + "findUserByNameVulnerable(Connection, String).");
        System.out.println("It requires a local training database to run.");
    }
}
