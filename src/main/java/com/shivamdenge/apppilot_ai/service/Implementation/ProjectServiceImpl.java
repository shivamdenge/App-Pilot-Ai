package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.project.ProjectRequestDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.ProjectSummaryResponseDTO;
import com.shivamdenge.apppilot_ai.entity.Project;
import com.shivamdenge.apppilot_ai.entity.ProjectMember;
import com.shivamdenge.apppilot_ai.entity.ProjectMemberId;
import com.shivamdenge.apppilot_ai.entity.User;
import com.shivamdenge.apppilot_ai.enums.ProjectRole;
import com.shivamdenge.apppilot_ai.error.ResourceNotFoundException;
import com.shivamdenge.apppilot_ai.mapper.ProjectMapper;
import com.shivamdenge.apppilot_ai.repository.ProjectMemberRepository;
import com.shivamdenge.apppilot_ai.repository.ProjectRepository;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.security.AuthUtil;
import com.shivamdenge.apppilot_ai.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;
    private final AuthUtil authUtil;

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO request) {

        Long userId = authUtil.getCurrentUserId();

//        User owner = userRepository.findById(userId)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Users", userId.toString()));

        User owner = userRepository.getReferenceById(userId); //This will not make db call

        Project project = Project.builder().name(request.name()).isPublic(false).build();
        project = projectRepository.save(project);

        ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), owner.getId());
        ProjectMember projectMember = ProjectMember.builder().id(projectMemberId).projectRole(ProjectRole.OWNER).user(owner).invitedAt(Instant.now()).acceptedAt(Instant.now()).project(project).build();
        projectMemberRepository.save(projectMember);


        return projectMapper.toProjectResponseDTO(project);
    }

    @Override
    public List<ProjectSummaryResponseDTO> getUserProjects() {
        Long userId = authUtil.getCurrentUserId();
        var project = projectRepository.findAllAccessibleByUser(userId);
        return projectMapper.toListOfProjectSummaryResponseDTO(project);
    }

    @Override
    @PreAuthorize("@security.canViewProject(#projectId)")
    public ProjectResponseDTO getUserProjectById(Long projectId) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(projectId, userId);
        return projectMapper.toProjectResponseDTO(project);
    }


    @Override
    @PreAuthorize("@security.canEditProject(#projectId)")
    public ProjectResponseDTO updateProject(Long projectId, ProjectRequestDTO request) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(projectId, userId);


        project.setName(request.name());
        project = projectRepository.save(project);
        return projectMapper.toProjectResponseDTO(project);
    }

    @Override
    @PreAuthorize("@security.canDeleteProject(#projectId)")
    public void softDelete(Long projectId) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(projectId, userId);

        project.setDeletedAt(Instant.now());
        projectRepository.save(project);
    }

    /// INTERNAL METHOD
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(userId, projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", projectId.toString()));
    }

}
