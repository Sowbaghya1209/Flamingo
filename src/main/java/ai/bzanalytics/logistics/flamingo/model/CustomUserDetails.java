package ai.bzanalytics.logistics.flamingo.model;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


public class CustomUserDetails implements UserDetails {


	private UUID userId;


	private String email;


	private String password;


	private String status;


	private List<String> role;
	private String firstName;
	private String lastName;


	public CustomUserDetails(UUID userId, String email, String password, String status, List<String> role, String firstName,String lastName) {
		this.userId = userId;


		this.email = email;
		this.password = password;
		this.status = status;
		this.role = role;
		this.firstName=firstName;
		this.lastName=lastName;
	}


	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// Assign roles as granted authorities
		return role.stream()
				.map(roleName -> new SimpleGrantedAuthority("ROLE_" + roleName))
				.collect(Collectors.toList());
	}


	@Override
	public String getPassword() {
		return password;
	}


	@Override
	public String getUsername() {
		return email; // Assuming email is the username
	}


}
