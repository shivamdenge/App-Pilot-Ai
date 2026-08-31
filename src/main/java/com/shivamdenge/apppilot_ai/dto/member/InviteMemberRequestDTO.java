package com.shivamdenge.apppilot_ai.dto.member;

import com.shivamdenge.apppilot_ai.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record InviteMemberRequestDTO(
        @Email @NotBlank String username,
        @NotBlank ProjectRole role) {
}
