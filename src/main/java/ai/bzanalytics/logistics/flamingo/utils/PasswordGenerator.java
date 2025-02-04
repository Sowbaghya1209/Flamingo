package ai.bzanalytics.logistics.flamingo.utils;

import java.security.SecureRandom;
import java.util.UUID;

public class PasswordGenerator {

	public static String generateRandomPassword() {
		return UUID.randomUUID().toString().replace("-", "").substring(0, 10);
	}

}
