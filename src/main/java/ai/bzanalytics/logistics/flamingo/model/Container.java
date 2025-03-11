package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Container {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String containerId;

	private String vendorName;

	private LocalDate manufacturedDate;

	private String cscDetail;

	private Double grossWeight;

	private Double tireWeight;

	private String cha;

	private String suitableCargo;

	@ManyToOne
	@JoinColumn(name = "size_id")
	private ConstructionSize size;

	@ManyToOne
	@JoinColumn(name = "construction_material_id")
	private ConstructionMaterials constructionMaterial;

	@ManyToOne
	@JoinColumn(name = "status_id")
	private ContainerStatus status;

	@ManyToOne
	@JoinColumn(name = "damage_type_id")
	private ContainerDamageType damageType;

	@ManyToOne
	@JoinColumn(name = "grade_id")
	private ContainerGrade grade;
	@ManyToOne
	@JoinColumn(name = "gate_in_id")
	private GateIn gateIn;
	@ManyToOne
	@JoinColumn(name = "gate_out_id")
	private GateOut gateOut;


}