package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ContainerMovementDto {
    private Long id;
    private String containerId;
    private String vendor;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
}