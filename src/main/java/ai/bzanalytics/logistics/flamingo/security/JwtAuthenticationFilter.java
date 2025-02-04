package ai.bzanalytics.logistics.flamingo.security;

import ai.bzanalytics.logistics.flamingo.model.CustomUserDetails;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class JwtAuthenticationFilter implements Filter {

	private final JwtUtil jwtUtil;

	private final UserRepository userRepository;

	public JwtAuthenticationFilter(JwtUtil jwtUtil, UserRepository userRepository) {
		this.jwtUtil = jwtUtil;
		this.userRepository = userRepository;
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		String token = extractToken((HttpServletRequest) request);

		if (token != null && jwtUtil.verifyJwtToken(token) != null) {
			String email = jwtUtil.verifyJwtToken(token).getSubject();
			List<String> roles = Arrays.asList("USER", "ADMIN");
			// Retrieve user details and set authentication context
			var user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
			CustomUserDetails customUserDetails = new CustomUserDetails(user.getUserId(), user.getEmail(),
					user.getPassword(), user.getStatus().getName(), roles);

			var authentication = new UsernamePasswordAuthenticationToken(customUserDetails, null,
					customUserDetails.getAuthorities());
			SecurityContextHolder.getContext().setAuthentication(authentication);
		}

		chain.doFilter(request, response);
	}

	// Extract token from Authorization header
	private String extractToken(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authorization");

		if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7); // Return the token part after "Bearer "
		}
		return null;
	}

}