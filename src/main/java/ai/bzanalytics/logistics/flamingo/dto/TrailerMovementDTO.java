package ai.bzanalytics.logistics.flamingo.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TrailerMovementDTO {

	private Long id;

	private String movementType;

}
