package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;

import java.util.List;
import java.util.Optional;

public interface ConstructionSizeService {

	public void saveConstructionSize(String sizes);

	public String deleteConstructionSizeById(Long id);

	public Optional<ConstructionSize> getConstructionSizeById(Long id);

	public List<ConstructionSizeDTO> getAllConstructionSizes();

}
