package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ContainerStatusDTO {

	private Long id;

	private String containerStatus;

}
