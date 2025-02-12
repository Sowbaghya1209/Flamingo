package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConstructionMaterialsDTO {

	private Long id;

	private String constructionMaterials;

}
