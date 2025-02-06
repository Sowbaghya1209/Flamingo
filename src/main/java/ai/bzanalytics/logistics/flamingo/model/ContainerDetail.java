package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ContainerDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "construction_size_id", referencedColumnName = "id")
	private ConstructionSize constructionSize;

	private int numberOfContainers;

}
