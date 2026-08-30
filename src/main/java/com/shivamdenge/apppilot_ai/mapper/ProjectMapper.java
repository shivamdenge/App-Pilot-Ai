package com.shivamdenge.apppilot_ai.mapper;

import com.shivamdenge.apppilot_ai.dto.project.ProjectResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectSummaryResponseDTO;
import com.shivamdenge.apppilot_ai.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponseDTO toProjectResponseDTO(Project project);

    @Mapping(target = "projectName", source = "name")
    ProjectSummaryResponseDTO toProjectSummaryResponse(Project project);

    List<ProjectSummaryResponseDTO> toListOfProjectSummaryResponseDTO(List<Project> projects);

}
