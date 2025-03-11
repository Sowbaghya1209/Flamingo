package ai.bzanalytics.logistics.flamingo.seeder;

import ai.bzanalytics.logistics.flamingo.model.Status;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class StatusDataLoader {

    private final StatusRepository statusRepository;
    @PostConstruct
    public void init() {
        if (statusRepository.count() == 0) {
            Status status1 = Status.builder()
                    .name("UNVERIFIED")
                    .build();

            Status status2 = Status.builder()
                    .name("INPROGRESS")
                    .build();

            Status status3 = Status.builder()
                    .name("VERIFIED")
                    .build();

            Status status4 = Status.builder()
                    .name("CANCELLED")
                    .build();

            statusRepository.saveAll(Arrays.asList(status1, status2, status3, status4));

            System.out.println("Status data has been seeded.");
        } else {
            System.out.println("Status data is already seeded.");
        }
    }
}
