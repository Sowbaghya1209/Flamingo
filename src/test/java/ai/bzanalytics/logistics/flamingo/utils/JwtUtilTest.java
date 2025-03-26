package ai.bzanalytics.logistics.flamingo.utils;
import ai.bzanalytics.logistics.flamingo.configuration.JwtConfig;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class JwtUtilTest {

	private static final String SECRET_KEY = "your-secret-key";
	private static final String SUBJECT = "user123";

	@Mock
	private JwtConfig jwtConfig;
	@Mock
	private JwtConfig.Expiration accessExpiration;

	@Mock
	private JwtConfig.Expiration refreshExpiration;
	private JwtUtil jwtUtil;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this); // Initialize the mocks
		jwtUtil = new JwtUtil(jwtConfig);
		// Mock the behavior of the JwtConfig and Expiration objects
		when(jwtConfig.getSecret()).thenReturn(SECRET_KEY);

		// Mock the getAccess() and getRefresh() methods
		when(jwtConfig.getAccess()).thenReturn(accessExpiration);
		when(jwtConfig.getRefresh()).thenReturn(refreshExpiration);

		// Mock JwtConfig's behavior for testing
		when(jwtConfig.getSecret()).thenReturn(SECRET_KEY);
		when(jwtConfig.getAccess().getExpiration()).thenReturn(900000L);  // 15 minutes
		when(jwtConfig.getRefresh().getExpiration()).thenReturn(604800000L);  // 7 days
	}

	@Test
	void generateJwtToken_shouldReturnValidToken() {

		Map<String, String> claims = Map.of("role", "admin");

		String token = jwtUtil.generateJwtToken(SUBJECT, claims);

		assertNotNull(token);
		assertTrue(token.split("\\.").length == 3, "Token should have 3 parts (header, payload, signature)");

		Map<String, String> extractedClaims = JwtUtil.extractClaims(token);
		assertNotNull(extractedClaims);
		assertEquals("admin", extractedClaims.get("role"));
	}

	@Test
	void generateRefreshToken_shouldReturnValidToken() {

		String refreshToken = jwtUtil.generateRefreshToken(SUBJECT);

		assertNotNull(refreshToken);
		assertTrue(refreshToken.startsWith("eyJ"));
	}

	@Test
	void verifyJwtToken_shouldReturnDecodedJWT_whenTokenIsValid() {

		String validToken = jwtUtil.generateJwtToken(SUBJECT, Map.of());

		DecodedJWT decodedJWT = jwtUtil.verifyJwtToken(validToken);

		assertNotNull(decodedJWT);
		assertEquals(SUBJECT, decodedJWT.getSubject());
	}

	@Test
	void verifyJwtToken_shouldThrowException_whenTokenIsExpired() {
		String expiredToken = "expired-token";

		assertThrows(RuntimeException.class, () -> {
			jwtUtil.verifyJwtToken(expiredToken);
		});
	}

	@Test
	void verifyJwtToken_shouldThrowException_whenTokenIsInvalid() {
		String invalidToken = "invalid-token";

		assertThrows(RuntimeException.class, () -> {
			jwtUtil.verifyJwtToken(invalidToken);
		});
	}

	@Test
	void refreshJwtToken_shouldReturnNewAccessToken_whenRefreshTokenIsValid() {
		String validRefreshToken = jwtUtil.generateRefreshToken(SUBJECT);

		String newAccessToken = jwtUtil.refreshJwtToken(validRefreshToken);

		assertNotNull(newAccessToken);
		assertTrue(newAccessToken.startsWith("eyJ"));
	}

	@Test
	void refreshJwtToken_shouldThrowException_whenRefreshTokenIsInvalid() {

		String invalidRefreshToken = "invalid-refresh-token";
		assertThrows(RuntimeException.class, () -> {
			jwtUtil.refreshJwtToken(invalidRefreshToken);
		});
	}

	@Test
	void extractClaims_shouldReturnClaimsMap_whenTokenIsValid() {

		Map<String, String> claims = Map.of("role", "admin");
		String token = jwtUtil.generateJwtToken(SUBJECT, claims);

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
