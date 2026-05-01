package com.example.taskmanager.service;


import com.example.taskmanager.dto.LoginDto;
import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.entity.Users;
import com.example.taskmanager.jwt.JwtService;
import com.example.taskmanager.mapper.UserMapper;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAuthServiceImpl implements UserAuthService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
   private final JwtService jwtService;

    @Override
    public String login(LoginDto loginDto) {
        Users user=userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(()->new RuntimeException("user not found"));

                boolean ismatch= passwordEncoder.matches(loginDto.getPassword(),
                        user.getPassword());
                if(!ismatch){
                    throw new RuntimeException("Invalid password");
                }
        return jwtService.generateToken(user.getEmail());
    }

    @Override
    public UserResponseDto register(UserCreateDto userCreateDto) {

        Users user= new Users();
        user.setName(userCreateDto.getName());
        user.setEmail(userCreateDto.getEmail());

        user.setPassword(passwordEncoder.encode(userCreateDto.getPassword()));

        user.setRole(userCreateDto.getRole());
        user.setCreatedAt(userCreateDto.getCreatedAt());

        return UserMapper.toDto(userRepository.save(user));
    }
}
