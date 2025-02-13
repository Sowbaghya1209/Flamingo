package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;

import java.util.List;
import java.util.Optional;

public interface ConstructionMaterialService {

	public void storeConstructionMaterials(String materials);

	public List<ConstructionMaterialsDTO> getAllConstructionMaterials();

	public Optional<ConstructionMaterials> getConstructionMaterialById(Long id);

	public Object deleteConstructionMaterialById(Long id);

}
