package ai.bzanalytics.logistics.flamingo.utils;

import ai.bzanalytics.logistics.flamingo.configuration.JwtConfig;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JwtUtil {
	private final JwtConfig jwtConfig;

	public  String generateJwtToken(String subject, Map<String, String> claims) {
		Algorithm algorithm = Algorithm.HMAC256(jwtConfig.getSecret());
		var jwtBuilder = JWT.create()
				.withSubject(subject)
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + jwtConfig.getAccess().getExpiration()));

		claims.forEach(jwtBuilder::withClaim);
		return jwtBuilder.sign(algorithm);
	}

	public  String generateRefreshToken(String subject) {
		Algorithm algorithm = Algorithm.HMAC256(jwtConfig.getSecret());
		return JWT.create()
				.withSubject(subject)
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + jwtConfig.getRefresh().getExpiration()))
				.sign(algorithm);
	}

	public  DecodedJWT verifyJwtToken(String token) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(jwtConfig.getSecret());
			JWTVerifier verifier = JWT.require(algorithm).build();
			return verifier.verify(token);
		}
		catch (TokenExpiredException e) {
			throw new RuntimeException("Token has expired");
		}
		catch (JWTVerificationException e) {
			throw new RuntimeException("Invalid token");
		}
	}

	public  String refreshJwtToken(String refreshToken) {
		try {
			DecodedJWT decodedJWT = JWT.decode(refreshToken);
			String subject = decodedJWT.getSubject();
			return generateJwtToken(subject, Map.of());
		}
		catch (JWTDecodeException e) {
			throw new RuntimeException("Invalid refresh token");
		}
	}

	public static Map<String, String> extractClaims(String token) {
		try {

			DecodedJWT decodedJWT = JWT.decode(token);

			Map<String, String> claimsMap = new HashMap<>();

			decodedJWT.getClaims().forEach((key, claim) -> {
				claimsMap.put(key, claim.asString());
			});

			return claimsMap;
		}
		catch (JWTDecodeException e) {
			throw new RuntimeException("Invalid token, unable to extract claims.", e);
		}
	}

}