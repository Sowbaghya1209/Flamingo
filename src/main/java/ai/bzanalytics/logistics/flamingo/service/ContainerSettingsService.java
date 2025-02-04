package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import ai.bzanalytics.logistics.flamingo.model.ContainerMoveType;

import java.util.List;

public interface ContainerSettingsService {

	public List<ContainerGradeDTO> getAllContainerGrades();

	public List<ContainerDamageTypeDTO> getAllContainerDamageTypes();

	public List<ContainerMoveTypeDTO> getAllContainerMoveTypes();

	public String deleteContainerGradeById(Long id);

	public String deleteContainerDamageTypeById(Long id);

	public String deleteContainerMoveTypeById(Long id);

	public String saveContainerGrade(ContainerGradeDTO containerGradeDTO);

	public String saveContainerDamageType(ContainerDamageTypeDTO containerDamageTypeDTO);

	public String saveContainerMoveType(ContainerMoveTypeDTO containerMoveTypeDTO);

}