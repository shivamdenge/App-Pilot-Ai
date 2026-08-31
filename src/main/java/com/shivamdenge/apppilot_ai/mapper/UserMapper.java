package com.shivamdenge.apppilot_ai.mapper;

import com.shivamdenge.apppilot_ai.dto.auth.SignupRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.UserProfileResponseDTO;
import com.shivamdenge.apppilot_ai.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequestDTO requestDTO);

    UserProfileResponseDTO toUserProfileResponse(User user);
}
