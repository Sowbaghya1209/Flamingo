package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;

import java.util.List;
import java.util.UUID;

public interface AdminService {

	public String createUser(AdminDTO details);

	public String editUser(AdminDTO details);

	public AdminDTO searchUserById(UUID userId);

	public String deleteUser(UUID userId);

	public List<AdminDTO> getAllUsers();

}