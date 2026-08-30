package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.auth.UserProfileResponseDTO;

public interface UserService {
    UserProfileResponseDTO getUserProfile(Long userId);

    UserProfileResponseDTO getProfile(Long userId);
}
