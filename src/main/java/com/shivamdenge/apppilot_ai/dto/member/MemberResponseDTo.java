package com.shivamdenge.apppilot_ai.dto.member;

import com.shivamdenge.apppilot_ai.enums.ProjectRole;

import java.time.Instant;

public record MemberResponseDTo(Long userId,
                                String email,
                                String name,
                                ProjectRole projectRole,
                                Instant invitedAt)
{
}
