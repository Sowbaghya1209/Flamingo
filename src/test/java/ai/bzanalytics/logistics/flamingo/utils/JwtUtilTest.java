package ai.bzanalytics.logistics.flamingo.utils;

import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

	private static final String SECRET_KEY = "your-secret-key";

	private static final String SUBJECT = "user123";

	private JwtUtil jwtUtil;

	@BeforeEach
	void setUp() {
		jwtUtil = new JwtUtil();
	}

	@Test
	void generateJwtToken_shouldReturnValidToken() {

		Map<String, String> claims = Map.of("role", "admin");

		String token = JwtUtil.generateJwtToken(SUBJECT, claims);

		assertNotNull(token);
		assertTrue(token.split("\\.").length == 3, "Token should have 3 parts (header, payload, signature)");

		Map<String, String> extractedClaims = JwtUtil.extractClaims(token);
		assertNotNull(extractedClaims);
		assertEquals("admin", extractedClaims.get("role"));
	}

	@Test
	void generateRefreshToken_shouldReturnValidToken() {

		String refreshToken = JwtUtil.generateRefreshToken(SUBJECT);

		assertNotNull(refreshToken);
		assertTrue(refreshToken.startsWith("eyJ"));
	}

	@Test
	void verifyJwtToken_shouldReturnDecodedJWT_whenTokenIsValid() {

		String validToken = JwtUtil.generateJwtToken(SUBJECT, Map.of());

		DecodedJWT decodedJWT = JwtUtil.verifyJwtToken(validToken);

		assertNotNull(decodedJWT);
		assertEquals(SUBJECT, decodedJWT.getSubject());
	}

	@Test
	void verifyJwtToken_shouldThrowException_whenTokenIsExpired() {
		String expiredToken = "expired-token";

		assertThrows(RuntimeException.class, () -> {
			JwtUtil.verifyJwtToken(expiredToken);
		});
	}

	@Test
	void verifyJwtToken_shouldThrowException_whenTokenIsInvalid() {
		String invalidToken = "invalid-token";

		assertThrows(RuntimeException.class, () -> {
			JwtUtil.verifyJwtToken(invalidToken);
		});
	}

	@Test
	void refreshJwtToken_shouldReturnNewAccessToken_whenRefreshTokenIsValid() {
		String validRefreshToken = JwtUtil.generateRefreshToken(SUBJECT);

		String newAccessToken = JwtUtil.refreshJwtToken(validRefreshToken);

		assertNotNull(newAccessToken);
		assertTrue(newAccessToken.startsWith("eyJ"));
	}

	@Test
	void refreshJwtToken_shouldThrowException_whenRefreshTokenIsInvalid() {

		String invalidRefreshToken = "invalid-refresh-token";
		assertThrows(RuntimeException.class, () -> {
			JwtUtil.refreshJwtToken(invalidRefreshToken);
		});
	}

	@Test
	void extractClaims_shouldReturnClaimsMap_whenTokenIsValid() {

		Map<String, String> claims = Map.of("role", "admin");
		String token = JwtUtil.generateJwtToken(SUBJECT, claims);

		Map<String, String> extractedClaims = JwtUtil.extractClaims(token);

		assertNotNull(extractedClaims);
		assertEquals(4, extractedClaims.size());
		assertEquals("admin", extractedClaims.get("role"));
	}

	@Test
	void extractClaims_shouldThrowException_whenTokenIsInvalid() {

		String invalidToken = "invalid-token";

		assertThrows(RuntimeException.class, () -> {
			JwtUtil.extractClaims(invalidToken);
		});
	}

}
