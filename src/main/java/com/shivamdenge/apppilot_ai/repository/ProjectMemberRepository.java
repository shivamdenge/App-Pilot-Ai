package com.shivamdenge.apppilot_ai.repository;

import com.shivamdenge.apppilot_ai.entity.ProjectMember;
import com.shivamdenge.apppilot_ai.entity.ProjectMemberId;
import com.shivamdenge.apppilot_ai.enums.ProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember,Long> {

    List<ProjectMember> findByIdProjectId(Long projectId);

    boolean existsById(ProjectMemberId projectMemberId);

    Optional<ProjectMember> findById(ProjectMemberId projectMemberId);

    void deleteById(ProjectMemberId projectMemberId);

    @Query("""
        SELECT pm.projectRole FROM ProjectMember pm
        WHERE pm.id.projectId= :projectId
        AND pm.id.userId= :userId
        """)
    Optional<ProjectRole> findRoleByProjectIdAndUserId(@Param("projectId") Long projectId,@Param("userId") Long userId);

    @Query("""
            SELECT COUNT(pm) FROM ProjectMember pm
            WHERE pm.id.userId = :userId AND pm.projectRole = 'OWNER'
            """)
    int countProjectOwnedByUser(@Param("userId") Long userId);
}
