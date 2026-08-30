package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.project.ProjectRequestDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectSummaryResponseDTO;
import com.shivamdenge.apppilot_ai.entity.Project;
import com.shivamdenge.apppilot_ai.entity.User;
import com.shivamdenge.apppilot_ai.mapper.ProjectMapper;
import com.shivamdenge.apppilot_ai.repository.ProjectRepository;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO request, Long userId) {

        User owner = userRepository.findById(userId).orElseThrow();
        Project project = Project.builder()
                .name(request.name())
                .owner(owner)
                .isPublic(false)
                .build();

        project = projectRepository.save(project);

        return projectMapper.toProjectResponseDTO(project);
    }

    @Override
    public List<ProjectSummaryResponseDTO> getUserProjects(Long userId) {

        var project = projectRepository.findAllAccessibleByUser(userId);
        return projectMapper.toListOfProjectSummaryResponseDTO(project);
    }

    @Override
    public ProjectResponseDTO getUserProjectById(Long id, Long userId) {
        Project project = getAccessibleProjectById(id, userId);
        return projectMapper.toProjectResponseDTO(project);
    }


    @Override
    public ProjectResponseDTO updateProject(Long id, ProjectRequestDTO request, Long userId) {
        Project project = getAccessibleProjectById(id, userId);

        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("You are not allowed");
        }

        project.setName(request.name());
        project = projectRepository.save(project);
        return projectMapper.toProjectResponseDTO(project);
    }

    @Override
    public void softDelete(Long id, Long userId) {
        Project project = getAccessibleProjectById(id, userId);

        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("You are not allowed");
        }

        project.setDeletedAt(Instant.now());
        projectRepository.save(project);
    }

    /// INTERNAL METHOD
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(userId, projectId).orElseThrow();
    }

}
