package com.shivamdenge.apppilot_ai.mapper;

import com.shivamdenge.apppilot_ai.dto.member.MemberResponseDTo;
import com.shivamdenge.apppilot_ai.entity.ProjectMember;
import com.shivamdenge.apppilot_ai.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "projectRole", constant = "OWNER")
    MemberResponseDTo toProjectMemberResponseFromOwner(User owner);


    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "name", source = "user.name")
    MemberResponseDTo toProjectMemberResponseFromMember(ProjectMember projectMember);

}
