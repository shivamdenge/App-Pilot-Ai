package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.member.InviteMemberRequestDTO;
import com.shivamdenge.apppilot_ai.dto.member.MemberResponseDTO;
import com.shivamdenge.apppilot_ai.dto.member.UpdateMemberRoleRequestDTO;

import java.util.List;

public interface ProjectMemberService {

    List<MemberResponseDTO> getProjectMembers(Long projectId);

    MemberResponseDTO inviteMember(Long projectId, InviteMemberRequestDTO request);

    MemberResponseDTO updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequestDTO request);

    void removeProjectMember(Long projectId, Long memberId);
}
