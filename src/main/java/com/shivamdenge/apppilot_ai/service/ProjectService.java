package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.project.ProjectRequestDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectSummaryResponseDTO;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryResponseDTO> getUserProjects(Long userId);

    ProjectResponseDTO getUserProjectById(Long id, Long userId);

    ProjectResponseDTO createProject(ProjectRequestDTO request, Long userId);

    ProjectResponseDTO updateProject(Long id, ProjectRequestDTO request, Long userId);

    void softDelete(Long id, Long userId);
}
