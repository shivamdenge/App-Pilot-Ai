package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.auth.UserProfileResponseDTO;
import com.shivamdenge.apppilot_ai.error.ResourceNotFoundException;
import com.shivamdenge.apppilot_ai.repository.UserRepository;
import com.shivamdenge.apppilot_ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService , UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserProfileResponseDTO getUserProfile(Long userId) {
        return null;
    }

    @Override
    public UserProfileResponseDTO getProfile(Long userId) {
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow((()-> new ResourceNotFoundException("Username",username)));
    }
}
