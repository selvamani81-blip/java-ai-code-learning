package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

class OwaspTop3VulnerabilitiesTests {

	@Test
	void userNameIsBoundAsParameter() throws Exception {
		Connection connection = mock(Connection.class);
		PreparedStatement statement = mock(PreparedStatement.class);
		when(connection.prepareStatement("SELECT username, email FROM users WHERE username = ?"))
				.thenReturn(statement);
		when(statement.executeQuery()).thenReturn(mock(ResultSet.class));

		assertTrue(OwaspTop3Vulnerabilities.findUserByName(connection, "' OR '1'='1").isEmpty());
		verify(statement).setString(1, "' OR '1'='1");
	}

	@Test
	void accountAccessFollowsPolicy() {
		assertThrows(SecurityException.class,
				() -> OwaspTop3Vulnerabilities.viewAccount(1, 2, (user, account) -> false));
		assertDoesNotThrow(() -> OwaspTop3Vulnerabilities.viewAccount(1, 2, (user, account) -> true));
	}

	@Test
	void passwordsAreSaltedAndVerifiable() throws Exception {
		String first = OwaspTop3Vulnerabilities.hashPassword("s3cret");
		assertNotEquals(first, OwaspTop3Vulnerabilities.hashPassword("s3cret"));
		assertTrue(OwaspTop3Vulnerabilities.verifyPassword("s3cret", first));
		assertFalse(OwaspTop3Vulnerabilities.verifyPassword("wrong", first));
	}

}
