package com.shivamdenge.apppilot_ai.dto.member;

import com.shivamdenge.apppilot_ai.enums.ProjectRole;

public record UpdateMemberRoleRequestDTO(
        ProjectRole role
) {
}
