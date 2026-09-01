package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.project.ProjectRequestDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectSummaryResponseDTO;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryResponseDTO> getUserProjects();

    ProjectResponseDTO getUserProjectById(Long id);

    ProjectResponseDTO createProject(ProjectRequestDTO request);

    ProjectResponseDTO updateProject(Long id, ProjectRequestDTO request);

    void softDelete(Long id);
}
