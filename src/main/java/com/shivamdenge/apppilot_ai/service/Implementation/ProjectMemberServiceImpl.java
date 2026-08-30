package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.member.InviteMemberRequestDTO;
import com.shivamdenge.apppilot_ai.dto.member.MemberResponseDTo;
import com.shivamdenge.apppilot_ai.dto.member.UpdateMemberRoleRequestDTO;
import com.shivamdenge.apppilot_ai.entity.Project;
import com.shivamdenge.apppilot_ai.entity.ProjectMember;
import com.shivamdenge.apppilot_ai.entity.ProjectMemberId;
import com.shivamdenge.apppilot_ai.entity.User;
import com.shivamdenge.apppilot_ai.mapper.ProjectMemberMapper;
import com.shivamdenge.apppilot_ai.repository.ProjectMemberRepository;
import com.shivamdenge.apppilot_ai.repository.ProjectRepository;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.service.ProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectMemberServiceImpl implements ProjectMemberService {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;
    private final ProjectMemberMapper projectMemberMapper;
    private final UserRepository userRepository;

    @Override
    public List<MemberResponseDTo> getProjectMembers(Long projectId, Long userId) {

        Project project = getAccessibleProjectById(projectId, userId);
        List<MemberResponseDTo> memberResponseDToList = new ArrayList<>();

        memberResponseDToList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));

        memberResponseDToList.addAll(projectMemberRepository.findByIdProjectId(projectId).stream().map(projectMemberMapper::toProjectMemberResponseFromMember).toList());
        return memberResponseDToList;
    }

    @Override
    public MemberResponseDTo inviteMember(Long projectId, InviteMemberRequestDTO request, Long userId) {


        Project project = getAccessibleProjectById(projectId, userId);

        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Not Allowed");
        }

        User invitee = userRepository.findByEmail(request.email()).orElseThrow();

        if(invitee.getId().equals(userId)) {
            throw new RuntimeException("Cannot invite yourself");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());

        if (projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("Cannot invite once again");
        }

        ProjectMember projectMember = ProjectMember.builder().id(projectMemberId).projectRole(request.role()).project(project).user(invitee).invitedAt(Instant.now()).build();

        projectMember = projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public MemberResponseDTo updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequestDTO request, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Can not update role");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId).orElseThrow();
        projectMember.setProjectRole(request.role());
        projectMember = projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public void removeProjectMember(Long projectId, Long memberId, Long userId) {

        Project project = getAccessibleProjectById(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Can not remove member");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if (!projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("Member not found in project");
        }

        projectMemberRepository.deleteById(projectMemberId);
    }

    /// INTERNAL METHOD
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(userId, projectId).orElseThrow();
    }
}
