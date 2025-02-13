package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
@RequiredArgsConstructor
public class EditProfileServiceImpl implements EditProfileService {


    private UserRepository repository;


    @Override
    public boolean updateProfile(String email, SignUp editDetails) {


        Optional<UserAccount> optionalUser = repository.findByEmail(email);
        UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
        if (userAccount != null) {
            if (email != null) {
                userAccount.setEmail(email);
            }
            if (editDetails.getFirstName() != null) {
                userAccount.setFirstName(editDetails.getFirstName());
            }
            if (editDetails.getLastName() != null) {
                userAccount.setFirstName(editDetails.getLastName());
            }


            repository.save(userAccount);
            return true;
        }


        return false;
    }


    public boolean updateUserAccount(String email, SignUp editDetails) {
        Optional<UserAccount> optionalUser = repository.findByEmail(email);
        UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
        if (userAccount != null) {
            userAccount.setPassword(editDetails.getPassword());
            repository.save(userAccount);
            return true;
        }
        return false;
    }


    public SignUp getUserProfile(String email) {
        Optional<UserAccount> optionalUser = repository.findByEmail(email);
        UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
        SignUp dto = new SignUp();
        dto.setUserId(userAccount.getUserId());
        dto.setEmail(userAccount.getEmail());
        dto.setPassword(userAccount.getPassword());
        return dto;
    }


    public UserDetails getUserDetails(String email) {
        Optional<UserAccount> optionalUser = repository.findByEmail(email);
        UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
        UserDetails dto = new UserDetails();
        if (userAccount != null) {
            dto.setFirstName(userAccount.getFirstName());
            dto.setLastName(userAccount.getLastName());
            dto.setDepartment(userAccount.getDepartment());
            dto.setRole(userAccount.getRole().getRoleName());
        }
        return dto;
    }


}
