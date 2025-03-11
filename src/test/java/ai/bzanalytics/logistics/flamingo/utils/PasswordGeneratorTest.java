package ai.bzanalytics.logistics.flamingo.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PasswordGeneratorTest {

	@Test
	void generateRandomPassword_shouldReturnValidPassword() {

		String password = PasswordGenerator.generateRandomPassword();

		assertNotNull(password);

		assertEquals(10, password.length());

		assertFalse(password.contains("-"));

		assertTrue(password.matches("[a-f0-9]{10}"));
	}

	@Test
	void generateRandomPassword_shouldGenerateUniquePasswords() {
		String password1 = PasswordGenerator.generateRandomPassword();
		String password2 = PasswordGenerator.generateRandomPassword();

		assertNotEquals(password1, password2);
	}

}
