package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;

import java.util.List;

public interface AdminService {

	public String createUser(AdminDTO details);

	public String editUser(AdminDTO details);

	public AdminDTO viewUser(String email);

	public String deleteUser(String email);

	public List<AdminDTO> getAllUsers();

}
