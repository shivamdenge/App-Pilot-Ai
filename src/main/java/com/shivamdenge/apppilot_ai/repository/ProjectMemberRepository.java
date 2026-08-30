package com.shivamdenge.apppilot_ai.repository;

import com.shivamdenge.apppilot_ai.dto.member.MemberResponseDTo;
import com.shivamdenge.apppilot_ai.entity.ProjectMember;
import com.shivamdenge.apppilot_ai.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember,Long> {

    List<ProjectMember> findByIdProjectId(Long projectId);

    boolean existsById(ProjectMemberId projectMemberId);

    Optional<ProjectMember> findById(ProjectMemberId projectMemberId);

    void deleteById(ProjectMemberId projectMemberId);
}
