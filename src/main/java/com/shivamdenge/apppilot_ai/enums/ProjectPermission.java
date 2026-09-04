package com.shivamdenge.apppilot_ai.enums;

import lombok.Getter;

@Getter
public enum ProjectPermission {
    VIEW("project:view"),
    EDIT("project:edit"),
    DELETE("project:delete"),

    MANAGE_MEMBERS("project_members:manage"),
    VIEW_MEMBERS("project_members:view");

    private final String value;

    ProjectPermission(String value) {
        this.value = value;
    }
}
