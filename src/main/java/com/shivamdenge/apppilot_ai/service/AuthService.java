package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.auth.AuthResponseDTO;
import com.shivamdenge.apppilot_ai.dto.auth.LoginRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.SignupRequestDTO;

public interface AuthService {
    AuthResponseDTO signup(SignupRequestDTO requestDTO);

    AuthResponseDTO login(LoginRequestDTO requestDTO);
}
