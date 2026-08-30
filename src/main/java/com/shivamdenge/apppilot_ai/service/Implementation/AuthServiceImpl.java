package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.auth.AuthResponseDTO;
import com.shivamdenge.apppilot_ai.dto.auth.LoginRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.SignupRequestDTO;
import com.shivamdenge.apppilot_ai.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponseDTO signup(SignupRequestDTO requestDTO) {
        return null;
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO requestDTO) {
        return null;
    }
}
