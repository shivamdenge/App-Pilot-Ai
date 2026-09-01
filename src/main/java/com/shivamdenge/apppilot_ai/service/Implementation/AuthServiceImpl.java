package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.auth.AuthResponseDTO;
import com.shivamdenge.apppilot_ai.dto.auth.LoginRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.SignupRequestDTO;
import com.shivamdenge.apppilot_ai.entity.User;
import com.shivamdenge.apppilot_ai.error.BadRequestException;
import com.shivamdenge.apppilot_ai.mapper.UserMapper;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.security.AuthUtil;
import com.shivamdenge.apppilot_ai.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponseDTO signup(SignupRequestDTO requestDTO) {

        userRepository.findByUsername(requestDTO.username()).ifPresent(user -> {
            throw new BadRequestException("User already exists with username: " + requestDTO.username());
        });

        User user = userMapper.toEntity(requestDTO);
        user.setPassword(passwordEncoder.encode(requestDTO.password()));
        user = userRepository.save(user);

        String token = authUtil.generateAccessToken(user);
        return new AuthResponseDTO(token, userMapper.toUserProfileResponse(user));
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO requestDTO) {

        Authentication authentication = authenticationManager
                .authenticate
                        (new UsernamePasswordAuthenticationToken(requestDTO.username(),requestDTO.password()));

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);
        return new AuthResponseDTO(token, userMapper.toUserProfileResponse(user));
    }
}
