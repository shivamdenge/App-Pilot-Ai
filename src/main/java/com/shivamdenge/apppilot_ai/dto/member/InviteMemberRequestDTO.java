package com.shivamdenge.apppilot_ai.dto.member;

import com.shivamdenge.apppilot_ai.enums.ProjectRole;

public record InviteMemberRequestDTO(String email,
                                     ProjectRole role) {
}
