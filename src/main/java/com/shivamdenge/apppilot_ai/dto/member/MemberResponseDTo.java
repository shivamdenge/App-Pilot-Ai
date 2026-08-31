package com.shivamdenge.apppilot_ai.dto.member;

import com.shivamdenge.apppilot_ai.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public record MemberResponseDTo(Long userId,
                                @Email @NotBlank String username,
                                @NotBlank String name,
                                @NotBlank ProjectRole projectRole,
                                Instant invitedAt)
{
}
