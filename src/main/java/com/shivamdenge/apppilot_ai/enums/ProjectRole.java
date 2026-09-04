package com.shivamdenge.apppilot_ai.enums;

import lombok.Getter;

import java.util.Set;

import static com.shivamdenge.apppilot_ai.enums.ProjectPermission.*;

@Getter
public enum ProjectRole {
    EDITOR(Set.of(VIEW, EDIT, DELETE, VIEW_MEMBERS)),
    VIEWER(Set.of(VIEW, VIEW_MEMBERS)),
    OWNER(Set.of(VIEW, EDIT, DELETE, MANAGE_MEMBERS, VIEW_MEMBERS));

    private final Set<ProjectPermission> projectPermissions;

    ProjectRole(Set<ProjectPermission> projectPermissions) {
        this.projectPermissions = projectPermissions;
    }
}
